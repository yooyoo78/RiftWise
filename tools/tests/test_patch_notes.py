"""Tests for the patch-notes pipeline. Run: python3 -m unittest discover -s tools/tests -v"""
import copy
import json
import os
import sys
import tempfile
import unittest

HERE = os.path.dirname(os.path.abspath(__file__))
TOOLS = os.path.dirname(HERE)
ROOT = os.path.dirname(TOOLS)
sys.path.insert(0, TOOLS)

import riot_patch_notes as rpn  # noqa: E402
import update_readme_patch  # noqa: E402
import check_patch_notes  # noqa: E402
import build_standalone_pack as bsp  # noqa: E402

FIXTURES = os.path.join(HERE, "fixtures")


def fixture(name):
    with open(os.path.join(FIXTURES, name), encoding="utf-8") as f:
        return f.read()


class ParseRiotArticle(unittest.TestCase):
    def setUp(self):
        self.d = rpn.details_from_article(fixture("riot_7_3i_next_data.json"), "7.3i")
        self.by = {c["targetName"]: c for c in self.d["changes"]}

    def test_all_7_3i_targets_parsed(self):
        self.assertEqual(
            ["Fizz", "Ezreal", "Kayle", "Milio", "Ziggs", "Seraphine", "Alistar", "Diana",
             "Stormsurge", "Radiant Virtue", "Knight's Vow"],
            [c["targetName"] for c in self.d["changes"]],
        )

    def test_numbers_come_from_riot_text(self):
        self.assertIn("100% → 85%", self.by["Fizz"]["detailEn"])
        self.assertIn("135% Attack Damage + 30% Ability Power → 25/55/85/115 + 125% Attack Damage + 40% Ability Power",
                      self.by["Ezreal"]["detailEn"])
        self.assertIn("10s → 7s", self.by["Ezreal"]["detailEn"])
        self.assertIn("525 → 550", self.by["Kayle"]["detailEn"])
        self.assertIn("575 → 600", self.by["Kayle"]["detailEn"])
        self.assertIn("2800 → 2900", self.by["Stormsurge"]["detailEn"])
        self.assertIn("12% → 10%", self.by["Knight's Vow"]["detailEn"])
        self.assertIn("4 → 5", self.by["Ziggs"]["detailTh"])

    def test_change_types(self):
        expected = {"Fizz": "NERF", "Ezreal": "ADJUST", "Kayle": "BUFF", "Diana": "BUFF",
                    "Stormsurge": "NERF", "Radiant Virtue": "NERF", "Knight's Vow": "NERF", "Alistar": "BUFF"}
        for name, ctype in expected.items():
            self.assertEqual(ctype, self.by[name]["changeType"], name)

    def test_thai_headline_is_not_placeholder(self):
        self.assertNotIn(check_patch_notes.PLACEHOLDER_TH, self.d["headlineTh"])
        self.assertIn("Fizz", self.d["headlineTh"])
        rpn.validate_changes(self.d["changes"])

    def test_rich_text_sections_skip_aram(self):
        d = rpn.details_from_article(fixture("riot_7_3h_next_data.json"), "7.3h")
        names = [c["targetName"] for c in d["changes"]]
        for t in ("Tryndamere", "Blade of the Ruined King", "Fated Ashes", "Teleport", "Bounty System"):
            self.assertIn(t, names)
        for t in ("Aatrox", "Bard - Season-Exclusive Changes", "Warwick"):
            self.assertNotIn(t, names)
        self.assertEqual("NERF", next(c for c in d["changes"] if c["targetName"] == "Bounty System")["changeType"])


class Override(unittest.TestCase):
    def test_7_3i_override_is_valid_and_complete(self):
        ov = rpn.load_override("7.3i")
        self.assertIsNotNone(ov)
        self.assertEqual(11, len(ov["changes"]))
        parsed = rpn.details_from_article(fixture("riot_7_3i_next_data.json"), "7.3i")
        self.assertEqual([c["targetName"] for c in parsed["changes"]], [c["targetName"] for c in ov["changes"]])

    def test_apply_override_wins(self):
        entry = {"version": "7.3i", "headlineTh": "x", "changes": []}
        out = rpn.apply_override(entry, {"headlineTh": "y", "changes": [{"targetName": "A"}]})
        self.assertEqual("y", out["headlineTh"])
        self.assertEqual(1, len(out["changes"]))
        self.assertEqual([], entry["changes"])


class Builder(unittest.TestCase):
    def test_existing_empty_entry_is_filled_from_core(self):
        pack_notes = [{"version": "7.3i", "headlineTh": "old", "isActive": True, "changes": []}]
        core = [{"version": "7.3i", "headlineTh": "new", "changes": [{"targetName": "Fizz"}]}]
        with tempfile.TemporaryDirectory() as empty:
            merged, newest, added = bsp.merge_patch_notes(pack_notes, core, overrides_dir=empty)
        self.assertEqual("7.3i", newest)
        self.assertEqual([], added)
        self.assertEqual("new", merged[0]["headlineTh"])
        self.assertEqual(1, len(merged[0]["changes"]))

    def test_existing_filled_entry_is_kept(self):
        pack_notes = [{"version": "7.3h", "summaryTh": "pack text", "isActive": True, "changes": [{"targetName": "A"}]}]
        core = [{"version": "7.3h", "summaryTh": "core text", "changes": [{"targetName": "B"}]}]
        with tempfile.TemporaryDirectory() as empty:
            merged, _, _ = bsp.merge_patch_notes(pack_notes, core, overrides_dir=empty)
        self.assertEqual("pack text", merged[0]["summaryTh"])

    def test_source_label_follows_patch(self):
        label = "Wild Rift Patch 7.3h OTA Pack • data: WrTrueMeta (wrtruemeta.com) + official Riot patch notes"
        self.assertEqual(
            "Wild Rift Patch 7.3i OTA Pack • data: WrTrueMeta (wrtruemeta.com) + official Riot patch notes",
            bsp.refresh_source_label(label, "7.3i"),
        )
        self.assertTrue(bsp.refresh_source_label("Signed OTA", "7.4a").startswith("Wild Rift Patch 7.4a"))


class Readme(unittest.TestCase):
    def test_rewrite(self):
        text = "x\n* **เป้าหมายข้อมูลเกม:** Wild Rift Official Patch 7.3h\ny\n"
        new, prev = update_readme_patch.rewrite(text, "7.3i")
        self.assertEqual("7.3h", prev)
        self.assertIn("Wild Rift Official Patch 7.3i\n", new)

    def test_repo_readme_matches_bundled_pack(self):
        with open(os.path.join(ROOT, "app", "src", "main", "assets", "data", "patch_pack.json"), encoding="utf-8") as f:
            patch = json.load(f)["patchVersion"]
        with open(os.path.join(ROOT, "README.md"), encoding="utf-8") as f:
            _, prev = update_readme_patch.rewrite(f.read(), patch)
        self.assertEqual(patch, prev)


class BundledPack(unittest.TestCase):
    def test_bundled_pack_patch_info_consistent(self):
        with open(os.path.join(ROOT, "app", "src", "main", "assets", "data", "patch_pack.json"), encoding="utf-8") as f:
            pack = json.load(f)
        self.assertEqual([], check_patch_notes.problems_for(pack))

    def test_checker_flags_empty_and_stale_label(self):
        pack = {"patchVersion": "7.3i", "sourceLabel": "Wild Rift Patch 7.3h OTA Pack",
                "patchNotes": [{"version": "7.3i", "isActive": True, "changes": [],
                                "headlineTh": "แพตช์ 7.3i: " + check_patch_notes.PLACEHOLDER_TH}]}
        probs = check_patch_notes.problems_for(copy.deepcopy(pack))
        self.assertEqual(3, len(probs))


if __name__ == "__main__":
    unittest.main()
