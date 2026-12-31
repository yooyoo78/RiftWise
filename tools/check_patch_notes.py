#!/usr/bin/env python3
"""Check that a pack's patch info is consistent (used by Android CI and the Daily Stats Pack workflow).

Usage: python3 tools/check_patch_notes.py [--pack app/src/main/assets/data/patch_pack.json] [--warn-only]

Fails (exit 1) when:
  * the active patchNotes entry is not the pack's patchVersion,
  * the active entry has an empty change list or the generic placeholder headline,
  * a change has an unknown changeType or empty EN/TH text,
  * the top-level sourceLabel names a different patch than patchVersion.
--warn-only prints the same problems as ::warning:: and exits 0.
"""
import argparse
import json
import os
import re
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
sys.path.insert(0, HERE)
import riot_patch_notes  # noqa: E402

PLACEHOLDER_TH = "อัปเดตสมดุลทางการจาก Riot Games"


def problems_for(pack):
    out = []
    patch = str(pack.get("patchVersion", ""))
    notes = pack.get("patchNotes") or []
    active = [n for n in notes if n.get("isActive")]
    if len(active) != 1:
        out.append(f"expected exactly 1 active patch note, found {len(active)}")
    note = active[0] if active else None
    if note and note.get("version") != patch:
        out.append(f"active patch note is {note.get('version')} but patchVersion is {patch}")
    if note:
        if not note.get("changes"):
            out.append(f"active patch {note.get('version')} has an empty change list")
        if PLACEHOLDER_TH in str(note.get("headlineTh", "")):
            out.append(f"active patch {note.get('version')} still has the placeholder Thai headline")
        try:
            riot_patch_notes.validate_changes(note.get("changes") or [], where=f"patch {note.get('version')}")
        except ValueError as e:
            out.append(str(e))
    m = re.search(r"Patch (\d+\.\d+[a-z]?)", str(pack.get("sourceLabel", "")))
    if m and m.group(1) != patch:
        out.append(f"sourceLabel names Patch {m.group(1)} but patchVersion is {patch}")
    return out


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--pack", default=os.path.join(ROOT, "app", "src", "main", "assets", "data", "patch_pack.json"))
    ap.add_argument("--warn-only", action="store_true")
    a = ap.parse_args()
    with open(a.pack, encoding="utf-8") as f:
        pack = json.load(f)
    problems = problems_for(pack)
    level = "warning" if a.warn_only else "error"
    for p in problems:
        print(f"::{level}::{os.path.relpath(a.pack, ROOT)}: {p}", file=sys.stderr)
    active = next((n for n in pack.get("patchNotes") or [] if n.get("isActive")), {})
    print(json.dumps({"ok": not problems, "patchVersion": pack.get("patchVersion"),
                      "activeChanges": len(active.get("changes") or []), "problems": problems}, ensure_ascii=False))
    sys.exit(1 if problems and not a.warn_only else 0)


if __name__ == "__main__":
    main()
