#!/usr/bin/env python3
"""Build and sign RiftWise standalone OTA data pack inside this repository.

Usage:
  python3 tools/build_standalone_pack.py --key-file /path/to/pack_key.pem
                                         [--core-dir data-pack/core]
                                         [--wrai-dir data-pack/wrai]
                                         [--overrides tools/overrides/riot_official.json]
                                         [--corrections tools/overrides/items_runes_corrections.json]
                                         [--assets-dest app/src/main/assets/data/patch_pack.json]
                                         [--pubkey tools/pack_public_key.pem]
                                         [--date YYYY-MM-DD]
                                         [--force]

Reads data-pack/core/patches.json and tools/overrides/riot_official.json, updates
data-pack/wrai/patch_pack.json in place without depending on any external repo
(such as yooyoo78/wr-patch), increments packVersion only when content changes
(or when --force is passed), signs with ECDSA P-256/SHA-256 via openssl, writes
data-pack/wrai/manifest.json, and copies the pack into app assets.
"""
import argparse
import base64
import copy
import datetime
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys
import tempfile

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from audit_items_runes import apply_corrections, load_corrections  # noqa: E402
import riot_patch_notes  # noqa: E402

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)


def patch_sort_key(version):
    m = re.fullmatch(r"(\d+)\.(\d+)([a-z]?)", str(version or "").strip())
    return (int(m.group(1)), int(m.group(2)), m.group(3)) if m else (-1, -1, "")


def load_json(path):
    with open(path, encoding="utf-8") as f:
        return json.load(f)


def save_json(path, doc):
    os.makedirs(os.path.dirname(os.path.abspath(path)), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(doc, f, ensure_ascii=False, indent=2)
        f.write("\n")


def slugify(name):
    return re.sub(r"[^a-z0-9]+", "", str(name or "").lower())


def verify_keypair(key_file, pubkey_file):
    if not key_file or not os.path.isfile(key_file):
        raise RuntimeError(f"Signing key file not found: {key_file}")
    if not os.path.isfile(pubkey_file):
        raise RuntimeError(f"Public key file not found: {pubkey_file}")
    derived = subprocess.run(
        ["openssl", "pkey", "-in", key_file, "-pubout"],
        capture_output=True,
        text=True,
    )
    if derived.returncode != 0:
        raise RuntimeError(f"Failed to derive public key from signing key: {derived.stderr.strip()}")
    expected = open(pubkey_file, encoding="utf-8").read().strip()
    if derived.stdout.strip() != expected:
        raise RuntimeError("Signing private key does not match tools/pack_public_key.pem")


def sign_bytes(data, key_file):
    with tempfile.TemporaryDirectory() as tmp:
        data_path = os.path.join(tmp, "payload.bin")
        sig_path = os.path.join(tmp, "sig.der")
        with open(data_path, "wb") as f:
            f.write(data)
        r = subprocess.run(
            ["openssl", "dgst", "-sha256", "-sign", key_file, "-out", sig_path, data_path],
            capture_output=True,
            text=True,
        )
        if r.returncode != 0:
            raise RuntimeError(f"openssl signing failed: {r.stderr.strip()}")
        return base64.b64encode(open(sig_path, "rb").read()).decode("ascii")


def merge_patch_notes(existing_notes, core_patches, overrides_dir=riot_patch_notes.OVERRIDES_DIR):
    by_ver = {}
    order = []
    for item in existing_notes or []:
        ver = str(item.get("version", "")).strip()
        if ver and ver not in by_ver:
            by_ver[ver] = copy.deepcopy(item)
            order.append(ver)

    added_versions = []
    for item in core_patches or []:
        ver = str(item.get("version", "")).strip()
        if not ver:
            continue
        if ver in by_ver:
            # The pack already has this version. Earlier builds copied it once and never looked again, so
            # a patch first synced with an empty change list (7.3i, pack #25) stayed empty forever. Take the
            # filled-in core entry when the pack copy has no changes.
            existing = by_ver[ver]
            if not existing.get("changes") and item.get("changes"):
                for k in ("headlineEn", "headlineTh", "summaryEn", "summaryTh", "sourceLabel", "releaseDate"):
                    if item.get(k):
                        existing[k] = item[k]
                existing["changes"] = copy.deepcopy(item["changes"])
            continue
        if ver not in by_ver:
            entry = {
                "version": ver,
                "releaseDate": item.get("releaseDate", ""),
                "headlineEn": item.get("headlineEn", f"Patch {ver}"),
                "headlineTh": item.get("headlineTh", f"แพตช์ {ver}"),
                "summaryEn": item.get("summaryEn", ""),
                "summaryTh": item.get("summaryTh", ""),
                "sourceLabel": item.get("sourceLabel", f"Official Wild Rift Patch {ver} Notes"),
                "isActive": False,
                "changes": copy.deepcopy(item.get("changes", [])),
            }
            by_ver[ver] = entry
            order.append(ver)
            added_versions.append(ver)

    for ver, entry in by_ver.items():
        override = riot_patch_notes.load_override(ver, overrides_dir) if overrides_dir else None
        if override:
            by_ver[ver] = riot_patch_notes.apply_override(entry, override)

    sorted_vers = sorted(by_ver.keys(), key=patch_sort_key, reverse=True)
    newest_ver = sorted_vers[0] if sorted_vers else ""
    merged = []
    for ver in sorted_vers:
        entry = by_ver[ver]
        entry["isActive"] = ver == newest_ver
        merged.append(entry)
    return merged, newest_ver, added_versions


def apply_riot_overrides(champions, overrides_doc):
    ov_champs = (overrides_doc or {}).get("champions", {})
    if not isinstance(ov_champs, dict) or not ov_champs:
        return 0
    touched = 0
    for champ in champions or []:
        if not isinstance(champ, dict):
            continue
        slug = slugify(champ.get("id") or champ.get("key") or champ.get("name") or champ.get("nameEn"))
        ov = ov_champs.get(slug)
        if not isinstance(ov, dict):
            continue
        changed = False
        if "roles" in ov and isinstance(champ.get("roles"), list) and champ.get("roles") != ov["roles"]:
            champ["roles"] = copy.deepcopy(ov["roles"])
            changed = True
        if "difficulty" in ov and "difficulty" in champ and champ.get("difficulty") != ov["difficulty"]:
            champ["difficulty"] = ov["difficulty"]
            changed = True
        if changed:
            touched += 1
    return touched


PATCH_IN_LABEL = re.compile(r"Patch \d+\.\d+[a-z]?")


def refresh_source_label(label, patch_version):
    """Keep the pack's top-level sourceLabel on the current patch (it said "Patch 7.3h" in the 7.3i pack)."""
    label = str(label or "").strip()
    if not patch_version:
        return label
    if not label:
        return f"Wild Rift Patch {patch_version} OTA Pack • official Riot patch notes"
    if PATCH_IN_LABEL.search(label):
        return PATCH_IN_LABEL.sub(f"Patch {patch_version}", label, count=1)
    return f"Wild Rift Patch {patch_version} OTA Pack • {label}"


def active_note(pack):
    notes = pack.get("patchNotes") or []
    return next((n for n in notes if n.get("isActive")), notes[0] if notes else None)


def canonical_content(pack):
    clone = copy.deepcopy(pack)
    clone.pop("packVersion", None)
    clone.pop("lastUpdated", None)
    return json.dumps(clone, ensure_ascii=False, sort_keys=True)


def main():
    ap = argparse.ArgumentParser(description="Build and sign standalone RiftWise OTA data pack")
    ap.add_argument("--core-dir", default=os.path.join(ROOT, "data-pack", "core"))
    ap.add_argument("--wrai-dir", default=os.path.join(ROOT, "data-pack", "wrai"))
    ap.add_argument("--overrides", default=os.path.join(HERE, "overrides", "riot_official.json"))
    ap.add_argument(
        "--corrections",
        default=os.path.join(HERE, "overrides", "items_runes_corrections.json"),
        help="item/rune corrections applied before signing (see tools/audit_items_runes.py)",
    )
    ap.add_argument("--assets-dest", default=os.path.join(ROOT, "app", "src", "main", "assets", "data", "patch_pack.json"))
    ap.add_argument("--key-file", default=os.environ.get("PACK_SIGNING_KEY_FILE", ""))
    ap.add_argument("--pubkey", default=os.path.join(HERE, "pack_public_key.pem"))
    ap.add_argument("--date", default=datetime.date.today().isoformat())
    ap.add_argument("--force", action="store_true")
    ap.add_argument("--dry-run", action="store_true")
    args = ap.parse_args()

    manifest_path = os.path.join(args.wrai_dir, "manifest.json")
    pack_path = os.path.join(args.wrai_dir, "patch_pack.json")
    core_patches_path = os.path.join(args.core_dir, "patches.json")

    if not os.path.isfile(manifest_path) or not os.path.isfile(pack_path):
        print(json.dumps({"updated": False, "error": f"Missing manifest/pack in {args.wrai_dir}"}))
        sys.exit(1)

    old_manifest = load_json(manifest_path)
    old_pack = load_json(pack_path)
    old_version = int(old_manifest.get("packVersion", 0))
    old_patch = str(old_manifest.get("patchVersion", old_pack.get("patchVersion", "")))

    new_pack = copy.deepcopy(old_pack)
    added_patches = []
    if os.path.isfile(core_patches_path):
        core_doc = load_json(core_patches_path)
        merged_notes, newest_ver, added_patches = merge_patch_notes(
            new_pack.get("patchNotes", []),
            core_doc.get("patches", []),
        )
        new_pack["patchNotes"] = merged_notes
        if newest_ver and patch_sort_key(newest_ver) >= patch_sort_key(old_patch):
            new_pack["patchVersion"] = newest_ver

    new_pack["sourceLabel"] = refresh_source_label(new_pack.get("sourceLabel"), new_pack.get("patchVersion"))

    active = active_note(new_pack)
    active_notes_empty = bool(active) and not active.get("changes")
    if active_notes_empty:
        print(
            f"::warning::Active patch {active.get('version')} has an empty change list in patchNotes. "
            f"Add tools/overrides/patch_notes/{active.get('version')}.json or fix tools/riot_patch_notes.py.",
            file=sys.stderr,
        )

    override_changes = 0
    if os.path.isfile(args.overrides):
        override_changes = apply_riot_overrides(new_pack.get("champions", []), load_json(args.overrides))

    correction_changes = []
    if args.corrections and os.path.isfile(args.corrections):
        correction_changes = apply_corrections(new_pack, load_corrections(args.corrections))

    content_changed = canonical_content(new_pack) != canonical_content(old_pack)
    if not content_changed and not args.force:
        print(json.dumps({
            "updated": False,
            "reason": "up_to_date",
            "currentVersion": old_version,
            "patchVersion": old_patch,
            "activePatchNotesEmpty": active_notes_empty,
        }, ensure_ascii=False))
        return

    new_version = old_version + 1
    new_patch = str(new_pack.get("patchVersion", old_patch))
    new_pack["packVersion"] = new_version
    new_pack["lastUpdated"] = args.date

    if args.dry_run:
        print(json.dumps({
            "updated": True,
            "dryRun": True,
            "oldVersion": old_version,
            "newVersion": new_version,
            "oldPatch": old_patch,
            "newPatch": new_patch,
            "addedPatches": added_patches,
            "overrideChanges": override_changes,
            "itemRuneCorrections": len(correction_changes),
            "activePatchNotesEmpty": active_notes_empty,
            "activePatchChanges": len((active or {}).get("changes") or []),
        }, ensure_ascii=False))
        return

    verify_keypair(args.key_file, args.pubkey)

    pack_bytes = (json.dumps(new_pack, ensure_ascii=False, indent=2) + "\n").encode("utf-8")
    pack_sha = hashlib.sha256(pack_bytes).hexdigest()
    pack_sig = sign_bytes(pack_bytes, args.key_file)

    new_manifest = copy.deepcopy(old_manifest)
    new_manifest["schemaVersion"] = int(old_manifest.get("schemaVersion", 1))
    new_manifest["patchVersion"] = new_patch
    new_manifest["packVersion"] = new_version
    new_manifest["releaseDate"] = args.date
    new_manifest["packFileName"] = "patch_pack.json"
    new_manifest["packSha256"] = pack_sha
    new_manifest["packSignatureBase64"] = pack_sig
    if new_patch != old_patch:
        new_manifest["notesEn"] = (
            f"Wild Rift {new_patch}: official patch notes synced standalone by RiftWise."
        )
        new_manifest["notesTh"] = (
            f"Wild Rift {new_patch}: อัปเดตแพตช์ทางการแบบ standalone โดย RiftWise"
        )

    os.makedirs(args.wrai_dir, exist_ok=True)
    with open(pack_path, "wb") as f:
        f.write(pack_bytes)
    save_json(manifest_path, new_manifest)

    if args.assets_dest:
        os.makedirs(os.path.dirname(os.path.abspath(args.assets_dest)), exist_ok=True)
        shutil.copy2(pack_path, args.assets_dest)

    print(json.dumps({
        "updated": True,
        "oldVersion": old_version,
        "newVersion": new_version,
        "oldPatch": old_patch,
        "newPatch": new_patch,
        "addedPatches": added_patches,
        "overrideChanges": override_changes,
        "itemRuneCorrections": len(correction_changes),
        "activePatchNotesEmpty": active_notes_empty,
        "activePatchChanges": len((active or {}).get("changes") or []),
    }, ensure_ascii=False))


if __name__ == "__main__":
    main()
