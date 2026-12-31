#!/usr/bin/env python3
"""Keep the README "game data target" line on the patch the OTA pack actually carries.

Usage:
  python3 tools/update_readme_patch.py [--pack data-pack/wrai/patch_pack.json] [--readme README.md] [--check]

Rewrites the line
  * **เป้าหมายข้อมูลเกม:** Wild Rift Official Patch 7.3h
to the pack's patchVersion. Prints JSON {"changed": bool, "patch": "...", "previous": "..."}.
--check does not write; exits 1 when the README does not match the pack (used by Android CI).
"""
import argparse
import json
import os
import re
import sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
LINE = re.compile(r"^(\* \*\*เป้าหมายข้อมูลเกม:\*\* Wild Rift Official Patch )(\S+)(.*)$", re.M)


def rewrite(text, patch):
    m = LINE.search(text)
    if not m:
        raise ValueError("README line '* **เป้าหมายข้อมูลเกม:** Wild Rift Official Patch ...' not found")
    previous = m.group(2)
    new_text = LINE.sub(lambda mm: f"{mm.group(1)}{patch}{mm.group(3)}", text, count=1)
    return new_text, previous


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--pack", default=os.path.join(ROOT, "data-pack", "wrai", "patch_pack.json"))
    ap.add_argument("--readme", default=os.path.join(ROOT, "README.md"))
    ap.add_argument("--check", action="store_true")
    a = ap.parse_args()

    with open(a.pack, encoding="utf-8") as f:
        patch = str(json.load(f).get("patchVersion", "")).strip()
    if not re.fullmatch(r"\d+\.\d+[a-z]?", patch):
        print(json.dumps({"changed": False, "error": f"bad patchVersion {patch!r} in {a.pack}"}))
        sys.exit(1)
    with open(a.readme, encoding="utf-8") as f:
        text = f.read()
    new_text, previous = rewrite(text, patch)
    changed = new_text != text
    if a.check:
        print(json.dumps({"ok": not changed, "patch": patch, "readme": previous}, ensure_ascii=False))
        if changed:
            print(f"::error::README says Patch {previous} but {os.path.relpath(a.pack, ROOT)} is {patch}. "
                  "Run: python3 tools/update_readme_patch.py", file=sys.stderr)
        sys.exit(1 if changed else 0)
    if changed:
        with open(a.readme, "w", encoding="utf-8") as f:
            f.write(new_text)
    print(json.dumps({"changed": changed, "patch": patch, "previous": previous}, ensure_ascii=False))


if __name__ == "__main__":
    main()
