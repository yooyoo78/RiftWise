#!/usr/bin/env python3
"""Sync Riot official patch info into Drakewise and wr-patch patches.json.

Usage:
  python3 tools/sync_riot_patch.py [--drakewise-data DIR] [--root-patches FILE] [--force-patch VERSION]

If a newer Riot patch is detected (or forced) that does not exist in patches.json,
it automatically adds a valid patch entry with bilingual headlines and Riot source link,
ensuring builds do not stall waiting for manual updates.
"""
import argparse, datetime, json, os, re, subprocess, sys, urllib.request

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import riot_patch_notes  # noqa: E402

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)

default_dw_data = (
    os.path.join(ROOT, "_src", "Drakewise", "app", "src", "main", "assets", "data")
    if os.path.isdir(os.path.join(ROOT, "_src", "Drakewise", "app", "src", "main", "assets", "data"))
    else os.path.join(ROOT, "data-pack", "core")
)
default_root_patches = (
    os.path.join(ROOT, "patches.json")
    if os.path.isfile(os.path.join(ROOT, "patches.json"))
    else os.path.join(ROOT, "data-pack", "core", "patches.json")
)

ap = argparse.ArgumentParser()
ap.add_argument("--drakewise-data", default=default_dw_data)
ap.add_argument("--root-patches", default=default_root_patches)
ap.add_argument("--force-patch", default=os.environ.get("FORCE_PATCH", ""))
args = ap.parse_args()


def load_json(p):
    if os.path.isfile(p):
        with open(p, encoding="utf-8") as f:
            return json.load(f)
    return None


def save_json(p, doc):
    with open(p, "w", encoding="utf-8") as f:
        json.dump(doc, f, ensure_ascii=False, indent=2)
        f.write("\n")


def detect_riot_patch(known_patches_file):
    cmd = [sys.executable, os.path.join(HERE, "check_riot_patch.py"), "--patches", known_patches_file]
    r = subprocess.run(cmd, capture_output=True, text=True)
    if r.returncode != 0:
        return None
    try:
        return json.loads(r.stdout.strip())
    except Exception:
        return None


def fetch_article_details(url, patch_ver):
    """Parse the official article into headline/summary/changes; never raises.

    The curated override (tools/overrides/patch_notes/<ver>.json) is applied by the caller and wins.
    """
    details = {
        "summaryEn": f"Official Wild Rift patch {patch_ver} notes and balance updates.",
        "summaryTh": f"อัปเดตสมดุลแชมเปียน ไอเทม และระบบเกมในแพตช์ {patch_ver} ตามประกาศทางการของ Riot Games",
        "headlineEn": f"Patch {patch_ver}: Official balance update",
        "headlineTh": f"แพตช์ {patch_ver}: อัปเดตสมดุลทางการจาก Riot Games",
        "changes": []
    }
    if not url:
        return details
    try:
        req = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0 (RiftWise patch sync)"})
        html = urllib.request.urlopen(req, timeout=30).read().decode("utf-8", "replace")
        parsed = riot_patch_notes.details_from_article(html, patch_ver)
        for k in ("headlineEn", "headlineTh", "summaryEn", "summaryTh"):
            if parsed.get(k):
                details[k] = parsed[k]
        details["changes"] = parsed.get("changes", [])
        print(f"Parsed {len(details['changes'])} change(s) from {url}")
    except Exception as e:  # noqa: BLE001
        print(f"::warning::Could not parse Riot patch article {url}: {e}")
    return details


def needs_refresh(entry, override):
    """An existing entry is rebuilt when it has no change list, or when a curated override differs."""
    if override:
        return riot_patch_notes.apply_override(entry, override) != entry
    return not entry.get("changes")


def refresh_existing(paths, version):
    """Fill in / correct an existing patches.json entry (e.g. 7.3i was added with changes: [])."""
    override = riot_patch_notes.load_override(version)
    touched = 0
    fetched = None
    for path in paths:
        doc = load_json(path) if os.path.isfile(path) else None
        if not doc or not isinstance(doc.get("patches"), list):
            continue
        for i, entry in enumerate(doc["patches"]):
            if entry.get("version") != version or not needs_refresh(entry, override):
                continue
            new_entry = dict(entry)
            if not entry.get("changes") and not (override and override.get("changes")):
                if fetched is None:
                    fetched = fetch_article_details(entry.get("sourceUrl", ""), version)
                if fetched.get("changes"):
                    for k in ("headlineEn", "headlineTh", "summaryEn", "summaryTh", "changes"):
                        new_entry[k] = fetched[k]
            new_entry = riot_patch_notes.apply_override(new_entry, override)
            if new_entry != entry:
                doc["patches"][i] = new_entry
                save_json(path, doc)
                touched += 1
                print(f"Refreshed patch {version} details in {path} ({len(new_entry.get('changes', []))} change(s)).")
    return touched


def newest_known(path):
    doc = load_json(path) or {}
    vs = [p.get("version", "") for p in doc.get("patches", []) if isinstance(p, dict)]
    key = lambda v: tuple(int(x) if x.isdigit() else x for x in re.findall(r"\d+|[a-z]", v))  # noqa: E731
    return max(vs, key=key) if vs else ""


def main():
    dw_patches = os.path.join(args.drakewise_data, "patches.json")
    target_ref = dw_patches if os.path.isfile(dw_patches) else args.root_patches
    if not os.path.isfile(target_ref):
        print(f"Warning: Neither {dw_patches} nor {args.root_patches} exists. Skipping patch sync.")
        sys.exit(0)

    target_patch = args.force_patch.strip()
    riot_url = ""
    pub_date = ""

    if not target_patch:
        detected = detect_riot_patch(target_ref)
        if detected and detected.get("new"):
            target_patch = detected.get("patch", "")
            riot_url = detected.get("url", "")
            pub_date = (detected.get("publishDate") or "").split("T")[0]
        else:
            print("No newer Riot patch detected.")
            known = newest_known(target_ref)
            if known:
                n = refresh_existing(list(dict.fromkeys([dw_patches, args.root_patches])), known)
                print(f"Patch {known}: {'refreshed' if n else 'details already complete'}.")
            sys.exit(0)

    if not target_patch:
        print("No patch to sync.")
        sys.exit(0)

    if not pub_date:
        pub_date = datetime.date.today().isoformat()
    if not riot_url:
        slug = target_patch.replace(".", "-")
        riot_url = f"https://wildrift.leagueoflegends.com/en-us/news/game-updates/wild-rift-patch-notes-{slug}"

    print(f"Syncing patch {target_patch} ({pub_date}) from {riot_url}...")
    details = fetch_article_details(riot_url, target_patch)
    override = riot_patch_notes.load_override(target_patch)

    entry = {
        "version": target_patch,
        "releaseDate": pub_date,
        "headlineEn": details["headlineEn"],
        "headlineTh": details["headlineTh"],
        "summaryEn": details["summaryEn"],
        "summaryTh": details["summaryTh"],
        "sourceLabel": f"Official Wild Rift Patch {target_patch} Notes (wildrift.leagueoflegends.com, {pub_date})",
        "changes": details["changes"],
        "sourceUrl": riot_url
    }
    entry = riot_patch_notes.apply_override(entry, override)
    if not entry["changes"]:
        print(f"::warning::Patch {target_patch} has an empty change list. Add tools/overrides/patch_notes/{target_patch}.json "
              "or fix the article parser (tools/riot_patch_notes.py).")

    modified_count = 0
    for path in (dw_patches, args.root_patches):
        if not os.path.isfile(path):
            continue
        doc = load_json(path)
        if not doc or not isinstance(doc.get("patches"), list):
            continue
        existing_versions = [p.get("version") for p in doc["patches"]]
        if target_patch in existing_versions:
            print(f"Patch {target_patch} already exists in {path}.")
            continue
        doc["patches"].insert(0, entry)
        save_json(path, doc)
        print(f"Successfully prepended patch {target_patch} into {path}")
        modified_count += 1

    modified_count += refresh_existing(list(dict.fromkeys([dw_patches, args.root_patches])), target_patch)
    print(f"Done syncing patch {target_patch}. Modified {modified_count} file(s).")


if __name__ == "__main__":
    main()
