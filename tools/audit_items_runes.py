#!/usr/bin/env python3
"""Audit and correct item / rune details in RiftWise data files.

Corrections live in tools/overrides/items_runes_corrections.json. Every number there
was checked against the official Wild Rift patch notes (7.3, 7.3a-7.3i) and the
WrTrueMeta item and rune data (https://wrtruemeta.com, used with credit). Riot wins
whenever the two disagree. Fields starting with "_" are provenance notes and are
never written into a pack.

Usage:
  python3 tools/audit_items_runes.py            # apply to bundled pack, 7.3f seed and test copies
  python3 tools/audit_items_runes.py --check    # report drift only, exit 1 when anything differs
  python3 tools/audit_items_runes.py --files a.json b.json

The signed OTA pack (data-pack/wrai/patch_pack.json) is NOT touched here: it is
signed, so tools/build_standalone_pack.py applies the same corrections (via
apply_corrections) when it builds and signs the next pack version.
"""
import argparse
import copy
import json
import os
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
DEFAULT_CORRECTIONS = os.path.join(HERE, "overrides", "items_runes_corrections.json")
DEFAULT_FILES = [
    "app/src/main/assets/data/patch_pack.json",
    "app/src/main/assets/patch_7_3f_seed.json",
    "app/src/test/resources/data/patch_pack.json",
    "app/src/test/resources/patch_7_3f_seed.json",
]
ALLOWED_SOURCE_TYPES = {"OFFICIAL_PATCH_NOTES", "CURATED_META_ESTIMATE", "CUSTOM_USER_PACK"}
ALLOWED_TAGS = {
    "ANTI_AP_BURST", "ANTI_AD_ARMOR", "ANTI_HEAL", "ANTI_TANK_PCT_HP", "ARMOR_PEN", "MAGIC_PEN",
    "ANTI_ATTACK_SPEED", "ANTI_CRIT", "ANTI_CC_QSS", "STASIS_SURVIVAL", "TENACITY", "BURST_SHIELD",
    "ENGAGE_MOBILITY",
}


def load_corrections(path=DEFAULT_CORRECTIONS):
    with open(path, encoding="utf-8") as f:
        doc = json.load(f)
    problems = []
    for kind in ("items", "runes"):
        for eid, fields in (doc.get(kind) or {}).items():
            st = fields.get("sourceType")
            if st is not None and st not in ALLOWED_SOURCE_TYPES:
                problems.append(f"{kind}.{eid}: unknown sourceType {st}")
            for t in fields.get("counterTags", []) or []:
                if t not in ALLOWED_TAGS:
                    problems.append(f"{kind}.{eid}: unknown counterTag {t}")
    if problems:
        raise ValueError("Invalid corrections file:\n  " + "\n  ".join(problems))
    return doc


def _fields(entry):
    return {k: v for k, v in entry.items() if not k.startswith("_")}


def apply_corrections(pack, corrections):
    """Apply corrections in place. Returns a list of (kind, id, field, old, new)."""
    changes = []
    for kind in ("items", "runes"):
        fixes = corrections.get(kind) or {}
        for entry in pack.get(kind) or []:
            if not isinstance(entry, dict):
                continue
            fix = fixes.get(entry.get("id"))
            if not fix:
                continue
            for field, new in _fields(fix).items():
                old = entry.get(field)
                if old != new:
                    changes.append((kind, entry["id"], field, copy.deepcopy(old), copy.deepcopy(new)))
                    entry[field] = copy.deepcopy(new)
    return changes


def _detect_format(raw):
    lines = raw.split("\n", 2)
    indent = 2
    if len(lines) > 1:
        stripped = lines[1].lstrip(" ")
        indent = max(1, len(lines[1]) - len(stripped))
    return indent, raw.endswith("\n")


def process_file(path, corrections, check_only):
    with open(path, encoding="utf-8") as f:
        raw = f.read()
    pack = json.loads(raw)
    changes = apply_corrections(pack, corrections)
    if changes and not check_only:
        indent, newline = _detect_format(raw)
        out = json.dumps(pack, ensure_ascii=False, indent=indent) + ("\n" if newline else "")
        with open(path, "w", encoding="utf-8") as f:
            f.write(out)
    return changes


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--corrections", default=DEFAULT_CORRECTIONS)
    ap.add_argument("--files", nargs="*", default=None)
    ap.add_argument("--check", action="store_true", help="report only; exit 1 when a file differs")
    ap.add_argument("--verbose", "-v", action="store_true")
    args = ap.parse_args()

    corrections = load_corrections(args.corrections)
    files = args.files or [os.path.join(ROOT, p) for p in DEFAULT_FILES]
    summary = {}
    drift = False
    for path in files:
        if not os.path.isfile(path):
            continue
        changes = process_file(path, corrections, args.check)
        rel = os.path.relpath(path, ROOT)
        summary[rel] = {
            "itemsChanged": len({c[1] for c in changes if c[0] == "items"}),
            "runesChanged": len({c[1] for c in changes if c[0] == "runes"}),
            "fieldsChanged": len(changes),
        }
        drift = drift or bool(changes)
        if args.verbose:
            for kind, eid, field, old, new in changes:
                print(f"{rel}: {kind}.{eid}.{field}: {old!r} -> {new!r}", file=sys.stderr)
    print(json.dumps({"check": args.check, "files": summary}, ensure_ascii=False, indent=2))
    if args.check and drift:
        sys.exit(1)


if __name__ == "__main__":
    main()
