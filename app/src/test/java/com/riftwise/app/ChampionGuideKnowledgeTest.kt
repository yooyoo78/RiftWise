package com.riftwise.app

import com.riftwise.app.data.model.AbilityInfo
import com.riftwise.app.data.model.AbilityTipResolver
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.data.model.BaseStatsEstimator
import com.riftwise.app.data.model.ChampionData
import com.riftwise.app.data.model.ChampionPatchHistoryHelper
import com.riftwise.app.data.model.ChampionRole
import com.riftwise.app.data.model.DamageType
import com.riftwise.app.data.model.DataSourceType
import com.riftwise.app.data.model.JungleGuideResolver
import com.riftwise.app.data.model.Lane
import com.riftwise.app.data.model.MetaTrendsBuilder
import com.riftwise.app.data.model.ObjectiveTimersGuide
import com.riftwise.app.data.model.PatchChangeEntry
import com.riftwise.app.data.model.PatchChangeType
import com.riftwise.app.data.model.PatchNoteData
import com.riftwise.app.data.model.PatchRoadmapSchedule
import com.riftwise.app.data.model.SituationalSwapResolver
import com.riftwise.app.data.model.SkillPriorityMatrixBuilder
import com.riftwise.app.data.model.TierRank
import com.riftwise.app.data.model.VideoGuideLinks
import com.riftwise.app.data.remote.ServerMetaSyncParser
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ChampionGuideKnowledgeTest {
  private fun sampleChamp(
    id: String = "ahri",
    nameEn: String = "Ahri",
    nameTh: String = "Ahri",
    role: ChampionRole = ChampionRole.MAGE,
    damageType: DamageType = DamageType.AP,
    tank: Int = 3,
    burst: Int = 8,
    mobility: Int = 8,
    cc: Int = 6,
  ): ChampionData =
    ChampionData(
      id = id,
      nameEn = nameEn,
      nameTh = nameTh,
      titleEn = "Test",
      titleTh = "ทดสอบ",
      roles = listOf(role),
      lanes = listOf(Lane.MID, Lane.JUNGLE),
      damageType = damageType,
      difficulty = 2,
      tierRank = TierRank.S,
      earlyPower = 6,
      midPower = 8,
      latePower = 7,
      burstRating = burst,
      dpsRating = 6,
      tankinessRating = tank,
      ccRating = cc,
      mobilityRating = mobility,
      sustainRating = 5,
      abilities =
        listOf(
          AbilityInfo("P", "Passive", "แพสซีฟ", "desc", "คำอธิบาย", ""),
          AbilityInfo("1", "Orb", "ลูกแก้ว", "desc", "คำอธิบาย", "7s"),
          AbilityInfo("2", "Fire", "ไฟ", "desc", "คำอธิบาย", "6s"),
          AbilityInfo("3", "Charm", "ชาร์ม", "desc", "คำอธิบาย", "12s"),
          AbilityInfo("4", "Dash", "พุ่ง", "desc", "คำอธิบาย", "60s"),
        ),
      strengthsEn = listOf("High mobility"),
      strengthsTh = listOf("คล่องตัวสูง"),
      weaknessesEn = listOf("Squishy"),
      weaknessesTh = listOf("ตัวบาง"),
      threatTags = emptyList(),
      starterItemId = "amplifying_tome",
      coreItemIds = listOf("ludens_echo", "lich_bane", "rabadons_deathcap", "infinity_orb", "void_staff"),
      defaultBootsId = "boots_of_mana",
      defaultEnchantId = "stasis",
      defaultKeystoneId = "electrocute",
      defaultMinorRuneIds = listOf("empowered_attack", "coup_de_grace", "eyeball_collector"),
      defaultSpellIds = listOf("flash", "ignite"),
      skillOrder = "Q > E > W",
      counterChampionIds = emptyList(),
      favorableAgainstIds = emptyList(),
      earlyPlanEn = "Early plan",
      earlyPlanTh = "แผนต้นเกม",
      midPlanEn = "Mid plan",
      midPlanTh = "แผนกลางเกม",
      latePlanEn = "Late plan",
      latePlanTh = "แผนท้ายเกม",
      patchVersion = "7.3h",
      lastUpdated = "2026-12-20",
      sourceType = DataSourceType.OFFICIAL_PATCH_NOTES,
    )

  @Test
  fun `ability tips, matrix, swaps, base stats, and video links work accurately`() {
    val ahri = sampleChamp()
    val tip = AbilityTipResolver.tipFor(ahri, ahri.abilities[3], AppLanguage.TH)
    assertTrue(tip.contains("Charm"))

    val matrix = SkillPriorityMatrixBuilder.buildMatrix("Q > E > W")
    assertEquals(15, matrix.size)
    assertEquals("Q", matrix[0].slot)
    assertEquals("R", matrix[4].slot)
    assertEquals("R", matrix[8].slot)
    assertEquals("R", matrix[12].slot)

    val loadout = ahri.resolveForLane(Lane.MID)
    val itemSwaps = SituationalSwapResolver.itemSwapsFor(ahri, loadout)
    assertTrue(itemSwaps.any { it.putItemId == "oceanids_trident" })
    assertTrue(itemSwaps.any { it.putItemId == "morellonomicon" })
    val runeSwaps = SituationalSwapResolver.runeSwapsFor(ahri, loadout)
    assertEquals(2, runeSwaps.size)
    assertEquals("first_strike", runeSwaps.first().putRuneId)

    val lv1 = BaseStatsEstimator.estimate(ahri, 1)
    val lv15 = BaseStatsEstimator.estimate(ahri, 15)
    assertTrue(lv15.hp > lv1.hp && lv15.armor > lv1.armor)

    val videos = VideoGuideLinks.linksFor(ahri)
    assertTrue(videos.any { it.url == "https://www.youtube.com/@lolegacy" })
    assertTrue(videos.any { it.url.contains("LoLegacy+Ahri") })
  }

  @Test
  fun `jungle guide, patch history filter, objective timers, roadmap, and composite score work`() {
    val leesin = sampleChamp(id = "leesin", nameEn = "Lee Sin", nameTh = "Lee Sin", role = ChampionRole.FIGHTER, damageType = DamageType.AD, burst = 8, mobility = 9)
    val jgLoadout = leesin.resolveForLane(Lane.JUNGLE)
    val jgGuide = JungleGuideResolver.buildFor(leesin, jgLoadout)
    assertTrue(jgGuide.clearRouteTh.isNotBlank())
    assertTrue(jgGuide.campComboTh.isNotBlank())
    assertTrue(jgGuide.earlyFlowTh.isNotBlank() && jgGuide.midFlowTh.isNotBlank() && jgGuide.lateFlowTh.isNotBlank())

    val notes =
      listOf(
        PatchNoteData(
          version = "7.3h",
          releaseDate = "2026-12-15",
          headlineEn = "Balance",
          headlineTh = "ปรับสมดุล",
          summaryEn = "Summary",
          summaryTh = "สรุป",
          sourceLabel = "Riot",
          isActive = true,
          changes =
            listOf(
              PatchChangeEntry("Lee Sin", PatchChangeType.NERF, "Q damage down", "ลดดาเมจ Q"),
              PatchChangeEntry("Garen", PatchChangeType.BUFF, "HP up", "เพิ่ม HP"),
            ),
        )
      )
    val filtered = ChampionPatchHistoryHelper.historyFor(leesin, notes)
    assertEquals(1, filtered.size)
    assertEquals("Lee Sin", filtered.first().targetName)

    assertFalse(ObjectiveTimersGuide.TIMERS.isEmpty())
    assertTrue(PatchRoadmapSchedule.daysUntil("2027-01-06", LocalDate.of(2026, 12, 22)) == 15L)

    val highBanScore = ServerMetaSyncParser.computeCompositeScore(50.5, 5.0, 40.0)
    val lowBanScore = ServerMetaSyncParser.computeCompositeScore(50.5, 5.0, 1.0)
    assertTrue(highBanScore > lowBanScore)
  }

  @Test
  fun `meta trends builder and expanded curated ability tips work accurately`() {
    val ezreal = sampleChamp(id = "ezreal", nameEn = "Ezreal", nameTh = "Ezreal").copy(winRatePct = 52.8, pickRatePct = 18.0, banRatePct = 6.0)
    val darius = sampleChamp(id = "darius", nameEn = "Darius", nameTh = "Darius", role = ChampionRole.FIGHTER, damageType = DamageType.AD).copy(winRatePct = 47.4, pickRatePct = 8.0, banRatePct = 12.0)
    val thresh = sampleChamp(id = "thresh", nameEn = "Thresh", nameTh = "Thresh", role = ChampionRole.SUPPORT, damageType = DamageType.AP).copy(winRatePct = 51.0, pickRatePct = 10.0, banRatePct = 5.0)

    assertTrue(AbilityTipResolver.tipFor(ezreal, ezreal.abilities[1], AppLanguage.TH).contains("Q"))
    assertTrue(AbilityTipResolver.tipFor(darius, darius.abilities[0], AppLanguage.EN).contains("Noxian Might"))
    assertTrue(AbilityTipResolver.tipFor(thresh, thresh.abilities[3], AppLanguage.EN).contains("flay", ignoreCase = true))

    val notes =
      listOf(
        PatchNoteData(
          version = "7.3h",
          releaseDate = "2026-12-15",
          headlineEn = "Balance",
          headlineTh = "ปรับสมดุล",
          summaryEn = "Summary",
          summaryTh = "สรุป",
          sourceLabel = "Riot",
          isActive = true,
          changes =
            listOf(
              PatchChangeEntry("Ezreal", PatchChangeType.BUFF, "Q damage up", "เพิ่มดาเมจ Q"),
              PatchChangeEntry("Darius", PatchChangeType.NERF, "Passive down", "ลดพาสซีฟ"),
            ),
        )
      )

    val snapshot = MetaTrendsBuilder.build(listOf(ezreal, darius, thresh), notes, limit = 2)
    assertEquals(2, snapshot.rising.size)
    assertEquals(2, snapshot.falling.size)
    assertEquals("ezreal", snapshot.rising.first().champion.id)
    assertEquals(PatchChangeType.BUFF, snapshot.rising.first().patchTag)
    assertEquals("darius", snapshot.falling.first().champion.id)
    assertEquals(PatchChangeType.NERF, snapshot.falling.first().patchTag)
  }

  @Test
  fun `marvie carbon theme is default and provides high contrast tokens`() {
    assertEquals(
      com.riftwise.app.data.model.AppDarkThemePreset.MARVIE_CARBON,
      com.riftwise.app.data.local.UserPreferences().darkThemePreset,
    )
    assertEquals(
      com.riftwise.app.data.model.AppDarkThemePreset.MARVIE_CARBON,
      com.riftwise.app.data.model.AppDarkThemePreset.fromId(null),
    )
    val palette = com.riftwise.app.ui.theme.riftPaletteFor(com.riftwise.app.data.model.AppDarkThemePreset.MARVIE_CARBON)
    assertEquals(androidx.compose.ui.graphics.Color(0xFF12181C), palette.background)
    assertEquals(androidx.compose.ui.graphics.Color(0xFFFFFFFF), palette.textPrimary)
    assertEquals(androidx.compose.ui.graphics.Color(0xFF3EE6A2), palette.primary)
    assertEquals(androidx.compose.ui.graphics.Color(0xFFFF5E6C), palette.secondary)
  }
}
