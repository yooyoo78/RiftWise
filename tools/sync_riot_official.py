#!/usr/bin/env python3
"""Update tools/overrides/riot_official.json from official Riot Wild Rift champion pages.

Usage:
  python3 tools/sync_riot_official.py [--overrides tools/overrides/riot_official.json]
                                      [--champions data-pack/core/champions.json]
                                      [--champion slug] [--all] [--dry-run]

Fetches official Riot champion metadata (roles, difficulty, P/Q/W/E/R ability names)
and only adds missing entries or fills blank fields without overwriting curated data.
Outputs a JSON summary to stdout.
"""
import argparse
import datetime
import json
import os
import re
import sys
import urllib.request

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
BASE_URL = "https://wildrift.leagueoflegends.com/en-us/champions"
ROLE_MAP = {
    "assassin": "ASSASSIN",
    "fighter": "FIGHTER",
    "mage": "MAGE",
    "marksman": "MARKSMAN",
    "support": "SUPPORT",
    "tank": "TANK",
}


def load_json(path, default=None):
    if os.path.isfile(path):
        with open(path, encoding="utf-8") as f:
            return json.load(f)
    return default


def save_json(path, doc):
    os.makedirs(os.path.dirname(os.path.abspath(path)), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(doc, f, ensure_ascii=False, indent=2)
        f.write("\n")


def slugify(name):
    return re.sub(r"[^a-z0-9]+", "", (name or "").lower())


def fetch_official_champion(slug):
    url = f"{BASE_URL}/{slug}/"
    req = urllib.request.Request(url, headers={"User-Agent": "RiftWise-official-sync/1.0"})
    html = urllib.request.urlopen(req, timeout=20).read().decode("utf-8", "replace")
    m = re.search(r'<script id="__NEXT_DATA__"[^>]*>(.*?)</script>', html, re.S)
    if not m:
        return None
    data = json.loads(m.group(1))
    result = {}

    def walk(obj):
        if isinstance(obj, dict):
            if not result.get("roles") and isinstance(obj.get("roles"), list):
                roles = []
                for r in obj["roles"]:
                    rname = r.get("name", "") if isinstance(r, dict) else str(r)
                    mapped = ROLE_MAP.get(rname.strip().lower())
                    if mapped and mapped not in roles:
                        roles.append(mapped)
                if roles:
                    result["roles"] = roles
            if "difficulty" not in result and isinstance(obj.get("difficulty"), dict):
                val = obj["difficulty"].get("value")
                if isinstance(val, (int, float)):
                    result["difficulty"] = int(val)
            elif "difficulty" not in result and isinstance(obj.get("difficulty"), int):
                result["difficulty"] = obj["difficulty"]
            if not result.get("abilities") and isinstance(obj.get("abilities"), list):
                keys = ["P", "Q", "W", "E", "R"]
                abilities = {}
                for idx, ab in enumerate(obj["abilities"][:5]):
                    if isinstance(ab, dict):
                        title = str(ab.get("title") or ab.get("name") or "").strip()
                        if title:
                            abilities[keys[idx]] = title
                if abilities:
                    result["abilities"] = abilities
            for v in obj.values():
                walk(v)
        elif isinstance(obj, list):
            for v in obj:
                walk(v)

    walk(data)
    if not result:
        return None
    result["officialSource"] = (
        f"Role, difficulty and ability names: {url} (Riot). "
        "Ratings and plans are RiftWise estimates."
    )
    return result


def main():
    ap = argparse.ArgumentParser(description="Sync official Riot champion metadata into riot_official.json")
    ap.add_argument("--overrides", default=os.path.join(HERE, "overrides", "riot_official.json"))
    ap.add_argument("--champions", default=os.path.join(ROOT, "data-pack", "core", "champions.json"))
    ap.add_argument("--champion", action="append", default=[], help="Specific champion slug(s) to sync")
    ap.add_argument("--all", action="store_true", help="Check all champions from champions.json")
    ap.add_argument("--dry-run", action="store_true", help="Do not write changes")
    args = ap.parse_args()

    doc = load_json(args.overrides, {
        "schema": 1,
        "note": (
            "Riot official fields. Applied LAST by standalone pack builder, "
            "so community imports never revert them. Only the fields listed here are touched."
        ),
        "champions": {},
    })
    champs_map = doc.setdefault("champions", {})
    today = datetime.date.today().isoformat()

    targets = [slugify(c) for c in args.champion if slugify(c)]
    if not targets:
        if args.all:
            cdata = load_json(args.champions, {}) or {}
            for ch in cdata.get("champions", []):
                s = slugify(ch.get("id") or ch.get("name"))
                if s and s not in targets:
                    targets.append(s)
        else:
            targets = list(champs_map.keys())

    updated = False
    added = []
    refreshed = []
    errors = []

    for slug in targets:
        try:
            fetched = fetch_official_champion(slug)
        except Exception as exc:  # noqa: BLE001
            errors.append({"slug": slug, "error": str(exc)})
            continue
        if not fetched:
            continue

        existing = champs_map.get(slug)
        if not isinstance(existing, dict):
            fetched["checked"] = today
            champs_map[slug] = fetched
            added.append(slug)
            updated = True
            continue

        changed_fields = False
        for key in ("roles", "difficulty", "abilities", "officialSource"):
            if key not in existing and key in fetched:
                existing[key] = fetched[key]
                changed_fields = True
            elif key == "abilities" and isinstance(existing.get("abilities"), dict):
                for ab_k, ab_v in fetched.get("abilities", {}).items():
                    if not existing["abilities"].get(ab_k):
                        existing["abilities"][ab_k] = ab_v
                        changed_fields = True
        if changed_fields:
            existing["checked"] = today
            refreshed.append(slug)
            updated = True

    if updated and not args.dry_run:
        save_json(args.overrides, doc)

    print(json.dumps({
        "updated": updated,
        "checkedCount": len(targets),
        "added": added,
        "refreshed": refreshed,
        "errors": errors,
    }, ensure_ascii=False))


if __name__ == "__main__":
    main()
