#!/usr/bin/env python3
"""Parse an official Wild Rift patch-notes article into RiftWise patchNotes entries.

The Riot article page (wildrift.leagueoflegends.com/.../wild-rift-patch-notes-X-Yz) is a Next.js
page. Its __NEXT_DATA__ JSON carries:
  * articleMasthead   - title, description, publishDate
  * characterChanges  - one block per champion: name, summary (html), changes[{title, description(html)}]
  * articleRichText   - items / spells / battlefield sections as <h2|h3>Section</h3><h4>Target</h4><p>..</p><ul><li>..</li></ul>

This module turns that into the same shape the app reads (PatchNoteData / PatchChangeEntry in
app/src/main/java/com/riftwise/app/data/model/MetaAndBuildModels.kt):
  {"targetName", "changeType": NEW|BUFF|NERF|ADJUST, "detailEn", "detailTh"}

Thai text is produced from a small stat glossary (numbers are copied verbatim from Riot). A curated
override in tools/overrides/patch_notes/<version>.json always wins over the parsed result, so a human
can replace the machine Thai with better wording without touching code.

CLI (debug):  python3 tools/riot_patch_notes.py <html-or-next-data.json> [--version 7.3i]
"""
import copy
import html as html_lib
import json
import os
import re
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
OVERRIDES_DIR = os.path.join(HERE, "overrides", "patch_notes")
CHANGE_TYPES = ("NEW", "BUFF", "NERF", "ADJUST")
NOTE_TEXT_FIELDS = ("headlineEn", "headlineTh", "summaryEn", "summaryTh", "sourceLabel", "releaseDate")

# Sections of the rich-text blade that describe ranked/normal game balance. Anything else
# (AAA ARAM, events, skins, system/UI changes) is not a balance change and is skipped.
BALANCE_SECTIONS = {
    "items": "item", "item": "item",
    "spells": "spell", "summoner spells": "spell",
    "runes": "rune", "rune": "rune",
    "battlefield": "system", "jungle": "system", "objectives": "system", "gameplay": "system",
}

NERF_WORDS = (
    "toning down", "tone down", "toned down", "too much", "too many", "too strong", "too safe",
    "reining", "rein in", "dialing back", "dial back", "scaling it back", "scale back", "nerf",
    "reverting", "overperform", "dominating", "in check", "bring its power back",
)
BUFF_WORDS = (
    "boost", "buff", "giving him", "giving her", "giving them", "giving it", "a little love",
    "strengthening", "improving", "struggl", "underperform", "more muscle",
)
ADJUST_WORDS = ("redistribut", "shifting")

# English stat label -> Thai label (longest first when replacing inside values).
STAT_TH = {
    "Damage to Monsters": "ดาเมจใส่มอนสเตอร์",
    "Damage Redirected": "ดาเมจที่รับแทน",
    "Healing per Second": "ฮีลต่อวินาที",
    "Healing for allies": "ฮีลให้เพื่อนร่วมทีม",
    "Self-healing": "ฮีลตัวเอง",
    "Shield Ability Power ratio": "สเกล AP ของโล่",
    "Base Shield": "โล่พื้นฐาน",
    "Shield": "โล่",
    "Armor per Level": "เกราะต่อเลเวล",
    "Attack Damage per Level": "AD ต่อเลเวล",
    "Attack Speed per Level": "AS ต่อเลเวล",
    "Health per Level": "เลือดต่อเลเวล",
    "Base Armor": "เกราะพื้นฐาน",
    "Base Health": "เลือดพื้นฐาน",
    "Base Attack Damage": "AD พื้นฐาน",
    "Base Mana Regen": "รีเจนมานาพื้นฐาน",
    "Movement Speed": "ความเร็วเคลื่อนที่",
    "Attack Range from level 5 onward": "ระยะโจมตีตั้งแต่เลเวล 5",
    "Attack Range from level 13 onward": "ระยะโจมตีตั้งแต่เลเวล 13",
    "Attack Range": "ระยะโจมตี",
    "Slow Duration": "ระยะเวลาสโลว์",
    "Cooldown": "คูลดาวน์",
    "Damage": "ดาเมจ",
    "Price": "ราคา",
    "Ability Power": "AP",
    "Attack Damage": "AD",
    "Armor": "เกราะ",
    "Magic Resist": "เวทต้านทาน",
    "Health": "เลือด",
    "Mana": "มานา",
}
VALUE_TH = (
    ("bonus Attack Damage", "โบนัส AD"),
    ("Attack Damage", "AD"),
    ("Ability Power", "AP"),
    ("Max Health", "เลือดสูงสุด"),
    ("(based on level)", "(ตามเลเวล)"),
)
SKIP_GROUP_TITLES = {"base stats", "passive", ""}


# ----------------------------------------------------------------------------- html helpers

def _text(fragment):
    s = re.sub(r"<br\s*/?>", " ", fragment or "", flags=re.I)
    s = re.sub(r"<[^>]+>", "", s)
    s = html_lib.unescape(s).replace("\u00a0", " ")
    return re.sub(r"\s+", " ", s).strip()


def _li_lines(fragment):
    """Top-level <li> texts; nested lists are flattened into the parent line."""
    out = []
    for li in re.findall(r"<li>(.*?)</li>", fragment or "", flags=re.S | re.I):
        t = _text(li)
        if t:
            out.append(t)
    return out


def extract_next_data(text):
    """Accept raw HTML or an already-extracted __NEXT_DATA__ JSON string/dict."""
    if isinstance(text, dict):
        return text
    s = text.strip()
    if s.startswith("{"):
        return json.loads(s)
    m = re.search(r'<script id="__NEXT_DATA__"[^>]*>(.*?)</script>', text, re.S)
    if not m:
        raise ValueError("no __NEXT_DATA__ in page")
    return json.loads(m.group(1))


def _blades(next_data):
    return (((next_data.get("props") or {}).get("pageProps") or {}).get("page") or {}).get("blades") or []


# ----------------------------------------------------------------------------- parsing

def parse_article(text):
    """Return {"title","description","publishDate","targets":[{name,kind,summary,groups:[{title,lines}]}]}"""
    nd = extract_next_data(text)
    out = {"title": "", "description": "", "publishDate": "", "targets": []}
    for blade in _blades(nd):
        btype = blade.get("type")
        if btype == "articleMasthead":
            out["title"] = _text(blade.get("title") or "")
            desc = blade.get("description")
            out["description"] = _text(desc.get("body") if isinstance(desc, dict) else desc or "")
            out["publishDate"] = str(blade.get("publishDate") or "")
        elif btype == "characterChanges":
            for ch in blade.get("characters") or []:
                name = ((ch.get("character") or {}).get("name") or "").strip()
                if not name:
                    continue
                groups = []
                for c in ch.get("changes") or []:
                    lines = _li_lines(((c.get("description") or {}).get("body")) or "")
                    if lines:
                        groups.append({"title": _text(c.get("title") or ""), "lines": lines})
                if groups:
                    out["targets"].append({
                        "name": _title_case(name),
                        "kind": "champion",
                        "summary": _text(((ch.get("summary") or {}).get("body")) or ""),
                        "groups": groups,
                    })
        elif btype == "articleRichText":
            out["targets"].extend(_parse_rich_text(((blade.get("richText") or {}).get("body")) or ""))
    return out


def _title_case(name):
    """FIZZ -> Fizz, KAI'SA -> Kai'Sa, DR. MUNDO -> Dr. Mundo, LEE SIN -> Lee Sin."""
    if not name.isupper():
        return name
    parts = re.split(r"([ '\-.])", name.lower())
    return "".join(p[:1].upper() + p[1:] if p and p not in " '-." else p for p in parts)


def _parse_rich_text(body):
    targets = []
    section_kind = None
    current = None
    group_title = ""
    tokens = re.finditer(r"<(h[1-6]|p|ul)\b[^>]*>(.*?)</\1>", body, flags=re.S | re.I)
    for m in tokens:
        tag, inner = m.group(1).lower(), m.group(2)
        if tag in ("h1", "h2", "h3"):
            key = _text(inner).lower()
            section_kind = BALANCE_SECTIONS.get(key)
            current = None
            continue
        if section_kind is None:
            continue
        if tag in ("h4", "h5", "h6"):
            current = {"name": _text(inner), "kind": section_kind, "summary": "", "groups": []}
            targets.append(current)
            group_title = ""
        elif tag == "p" and current is not None:
            t = _text(inner)
            if not t:
                continue
            # A long sentence is the designer note; a short phrase is a sub-heading (ability / "Base Stats").
            if len(t) > 60 or t.endswith((".", "!", "?")):
                current["summary"] = (current["summary"] + " " + t).strip()
            else:
                group_title = t
        elif tag == "ul" and current is not None:
            lines = _li_lines(inner)
            if lines:
                current["groups"].append({"title": group_title, "lines": lines})
    return [t for t in targets if t["groups"]]


# ----------------------------------------------------------------------------- building entries

def _classify_text(s):
    if any(w in s for w in ADJUST_WORDS):
        return "ADJUST"
    nerf = any(w in s for w in NERF_WORDS)
    buff = any(w in s for w in BUFF_WORDS)
    if nerf and not buff:
        return "NERF"
    if buff and not nerf:
        return "BUFF"
    return None


def classify(summary):
    """BUFF / NERF / ADJUST from Riot's designer note.

    Riot notes read "<problem>, so we're <action>". The action clause decides ("giving teams that are
    behind too much of a boost, so we're scaling it back" is a nerf), so classify the text after the
    last "we're" first and fall back to the whole note.
    """
    s = (summary or "").lower().replace("\u2019", "'")
    cut = max(s.rfind("we're"), s.rfind("we are"), s.rfind("we're"))
    if cut >= 0:
        verdict = _classify_text(s[cut:])
        if verdict:
            return verdict
    return _classify_text(s) or "ADJUST"


def _th_value(v):
    for en, th in VALUE_TH:
        v = v.replace(en, th)
    v = re.sub(r"(\d)s\b", r"\1 วิ", v)
    return v


def _split_line(line):
    if ":" in line:
        stat, val = line.split(":", 1)
        return stat.strip(), val.strip()
    return "", line.strip()


def _detail(groups, lang):
    parts = []
    for g in groups:
        title = g.get("title", "")
        prefix = "" if title.lower() in SKIP_GROUP_TITLES else title
        for line in g.get("lines", []):
            stat, val = _split_line(line)
            if lang == "th":
                stat_l = STAT_TH.get(stat, stat)
                val_l = _th_value(val)
            else:
                stat_l = stat.lower() if prefix and stat and not stat.isupper() else stat
                val_l = val
            label = " ".join(x for x in (prefix, stat_l) if x)
            parts.append(f"{label} {val_l}".strip() if label else val_l)
    if lang == "th":
        return ", ".join(parts)
    text = "; ".join(parts)
    return text if text.endswith(".") else text + "."


def build_changes(parsed):
    changes = []
    for t in parsed.get("targets", []):
        changes.append({
            "targetName": t["name"],
            "changeType": classify(t.get("summary", "")),
            "detailEn": _detail(t["groups"], "en"),
            "detailTh": _detail(t["groups"], "th"),
        })
    return changes


def _names(changes, ctype, kind_filter=None):
    return [c["targetName"] for c in changes if c["changeType"] == ctype]


def _join_th(names):
    if len(names) <= 1:
        return "".join(names)
    return ", ".join(names[:-1]) + " และ " + names[-1]


def _join_en(names):
    if len(names) <= 1:
        return "".join(names)
    return ", ".join(names[:-1]) + " & " + names[-1]


def build_texts(version, changes, description=""):
    buffs, nerfs, adj = (_names(changes, k) for k in ("BUFF", "NERF", "ADJUST"))
    head_en, head_th, sum_th = [], [], []
    if buffs:
        head_en.append(f"{_join_en(buffs[:4])} buffs")
        head_th.append(f"บัฟ {_join_th(buffs[:4])}")
        sum_th.append(f"บัฟ {_join_th(buffs)}")
    if nerfs:
        head_en.append(f"{_join_en(nerfs[:4])} nerfs")
        head_th.append(f"เนิร์ฟ {_join_th(nerfs[:4])}")
        sum_th.append(f"เนิร์ฟ {_join_th(nerfs)}")
    if adj:
        head_en.append(f"{_join_en(adj[:3])} adjusted")
        head_th.append(f"ปรับ {_join_th(adj[:3])}")
        sum_th.append(f"ปรับ {_join_th(adj)}")
    headline_en = f"Patch {version}: " + ("; ".join(head_en) if head_en else "Official balance update")
    headline_th = f"แพตช์ {version}: " + (" • ".join(head_th) if head_th else "อัปเดตสมดุลทางการจาก Riot Games")
    summary_en = description or f"Official Wild Rift patch {version} notes."
    summary_th = (" ".join(sum_th) + f" ตามประกาศแพตช์ {version} ทางการของ Riot Games") if sum_th else (
        f"อัปเดตสมดุลแชมเปียน ไอเทม และระบบเกมในแพตช์ {version} ตามประกาศทางการของ Riot Games")
    return {"headlineEn": headline_en, "headlineTh": headline_th, "summaryEn": summary_en, "summaryTh": summary_th}


def details_from_article(text, version):
    parsed = parse_article(text)
    changes = build_changes(parsed)
    out = build_texts(version, changes, parsed.get("description", ""))
    out["changes"] = changes
    out["publishDate"] = parsed.get("publishDate", "")
    return out


# ----------------------------------------------------------------------------- overrides

def override_path(version, overrides_dir=OVERRIDES_DIR):
    return os.path.join(overrides_dir, f"{version}.json")


def load_override(version, overrides_dir=OVERRIDES_DIR):
    p = override_path(version, overrides_dir)
    if not os.path.isfile(p):
        return None
    with open(p, encoding="utf-8") as f:
        doc = json.load(f)
    validate_changes(doc.get("changes", []), where=p)
    return doc


def validate_changes(changes, where="changes"):
    if not isinstance(changes, list):
        raise ValueError(f"{where}: changes must be a list")
    for i, c in enumerate(changes):
        for k in ("targetName", "changeType", "detailEn", "detailTh"):
            if not isinstance(c.get(k), str) or not c.get(k).strip():
                raise ValueError(f"{where}: changes[{i}].{k} missing/empty")
        if c["changeType"] not in CHANGE_TYPES:
            raise ValueError(f"{where}: changes[{i}].changeType={c['changeType']} not in {CHANGE_TYPES}")


def apply_override(entry, override):
    """Return a copy of entry with every field the override sets (text fields + changes)."""
    if not override:
        return entry
    out = copy.deepcopy(entry)
    for k in NOTE_TEXT_FIELDS:
        if isinstance(override.get(k), str) and override[k].strip():
            out[k] = override[k]
    if isinstance(override.get("changes"), list) and override["changes"]:
        out["changes"] = copy.deepcopy(override["changes"])
    return out


if __name__ == "__main__":
    if len(sys.argv) < 2:
        sys.exit(__doc__)
    ver = sys.argv[sys.argv.index("--version") + 1] if "--version" in sys.argv else "?"
    src = open(sys.argv[1], encoding="utf-8").read()
    print(json.dumps(details_from_article(src, ver), ensure_ascii=False, indent=2))
