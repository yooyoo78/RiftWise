package com.riftwise.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.data.model.BaseStatsEstimator
import com.riftwise.app.data.model.ChampionData
import com.riftwise.app.data.model.ChampionPatchHistoryItem
import com.riftwise.app.data.model.ItemData
import com.riftwise.app.data.model.JungleGuideResolver
import com.riftwise.app.data.model.Lane
import com.riftwise.app.data.model.PatchChangeType
import com.riftwise.app.data.model.ResolvedLaneLoadout
import com.riftwise.app.data.model.RuneData
import com.riftwise.app.data.model.SituationalSwapResolver
import com.riftwise.app.data.model.SkillPriorityMatrixBuilder
import com.riftwise.app.data.model.VideoGuideLinks
import com.riftwise.app.ui.components.HextechCard
import com.riftwise.app.ui.components.ItemIconSlot
import com.riftwise.app.ui.components.RuneIconSlot
import com.riftwise.app.ui.theme.AdvantageEmerald
import com.riftwise.app.ui.theme.ArcaneCyan
import com.riftwise.app.ui.theme.LocalRiftPalette
import com.riftwise.app.ui.theme.SkillViolet
import com.riftwise.app.ui.theme.ThreatCrimson
import com.riftwise.app.ui.theme.WarningAmber

// ============================================================================
// A3 — Quick Play 3-Step Card + Lv.1–15 Skill Priority Matrix
// ============================================================================

@Composable
fun QuickPlayAndSkillMatrixCard(
  champion: ChampionData,
  lane: Lane,
  skillOrder: String,
  lang: AppLanguage,
) {
  val palette = LocalRiftPalette.current
  val isTh = lang == AppLanguage.TH
  val steps = remember(champion.id, lane) { SkillPriorityMatrixBuilder.buildQuickPlaySteps(champion, lane) }
  val matrix = remember(skillOrder) { SkillPriorityMatrixBuilder.buildMatrix(skillOrder) }

  HextechCard(
    accentColor = palette.primary,
    modifier = Modifier.fillMaxWidth().testTag("detail_quick_play_card"),
  ) {
    Text(
      text = if (isTh) "แนวทางเล่นไว 3 ขั้นตอน (Quick Play)" else "3-Step Quick Play Guide",
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.Bold,
    )
    Spacer(modifier = Modifier.height(8.dp))
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      steps.forEach { step ->
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(8.dp))
              .background(palette.surfaceHigh.copy(alpha = 0.5f))
              .padding(10.dp),
          verticalAlignment = Alignment.Top,
        ) {
          Surface(color = palette.primary.copy(alpha = 0.16f), shape = RoundedCornerShape(6.dp)) {
            Text(
              text = step.number,
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = palette.primary,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
          Spacer(modifier = Modifier.width(10.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = if (isTh) step.titleTh else step.titleEn,
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = palette.textPrimary,
            )
            Text(
              text = if (isTh) step.detailTh else step.detailEn,
              style = MaterialTheme.typography.bodySmall,
              color = palette.textSecondary,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(12.dp))
    Text(
      text =
        if (isTh) "ตารางอัปสกิลรายเลเวล (Lv.1–15) • $skillOrder"
        else "Skill Priority Matrix (Lv.1–15) • $skillOrder",
      style = MaterialTheme.typography.labelLarge,
      fontWeight = FontWeight.SemiBold,
    )
    Spacer(modifier = Modifier.height(6.dp))
    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
      items(matrix) { cell ->
        val slotColor =
          when (cell.slot) {
            "R" -> WarningAmber
            "Q" -> palette.primary
            "W" -> AdvantageEmerald
            else -> ArcaneCyan
          }
        Column(
          modifier =
            Modifier.width(34.dp)
              .clip(RoundedCornerShape(6.dp))
              .border(1.dp, slotColor.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
              .background(slotColor.copy(alpha = 0.10f))
              .padding(vertical = 4.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Text(
            text = "${cell.level}",
            style = MaterialTheme.typography.labelSmall,
            color = palette.textSecondary,
          )
          Text(
            text = cell.slot,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = slotColor,
          )
        }
      }
    }
  }
}

// ============================================================================
// B3 (Special) — Jungle Clear, Camp Combo, First Item & 3-Phase Pathing
// ============================================================================

@Composable
fun JungleClearGuideCard(
  champion: ChampionData,
  laneLoadout: ResolvedLaneLoadout,
  itemMap: Map<String, ItemData>,
  lang: AppLanguage,
  onInspectItem: (ItemData) -> Unit,
) {
  val palette = LocalRiftPalette.current
  val isTh = lang == AppLanguage.TH
  val guide = remember(champion.id, laneLoadout) { JungleGuideResolver.buildFor(champion, laneLoadout) }
  val firstItem = itemMap[guide.firstItemId]

  HextechCard(
    accentColor = AdvantageEmerald,
    modifier = Modifier.fillMaxWidth().testTag("detail_jungle_guide_card"),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(Icons.Default.Forest, contentDescription = null, tint = AdvantageEmerald, modifier = Modifier.size(20.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = if (isTh) "คู่มือป่า (Jungle Clear & Pathing)" else "Jungle Clear & Pathing Guide",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = if (isTh) guide.archetypeTh else guide.archetypeEn,
          style = MaterialTheme.typography.labelSmall,
          color = AdvantageEmerald,
        )
      }
    }
    Spacer(modifier = Modifier.height(10.dp))

    JungleInfoBlock(
      label = if (isTh) "เส้นทางเคลียร์ป่าแนะนำ" else "Recommended Clear Route",
      body = if (isTh) guide.clearRouteTh else guide.clearRouteEn,
    )
    Spacer(modifier = Modifier.height(6.dp))
    JungleInfoBlock(
      label = if (isTh) "คอมโบเคลียร์แคมป์พื้นฐาน" else "Basic Camp-Clear Combo",
      body = if (isTh) guide.campComboTh else guide.campComboEn,
    )

    if (firstItem != null) {
      Spacer(modifier = Modifier.height(8.dp))
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(palette.surfaceHigh.copy(alpha = 0.55f))
            .clickable { onInspectItem(firstItem) }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        ItemIconSlot(
          item = firstItem,
          language = lang,
          onClick = { onInspectItem(firstItem) },
          size = 38.dp,
          showCost = false,
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text =
              if (isTh) "ไอเทมชิ้นแรก: ${firstItem.displayName(lang)}"
              else "First Item: ${firstItem.displayName(lang)}",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = if (isTh) guide.firstItemReasonTh else guide.firstItemReasonEn,
            style = MaterialTheme.typography.bodySmall,
            color = palette.textSecondary,
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(10.dp))
    Text(
      text = if (isTh) "การเดินเกม 3 ช่วง (Pathing & Tempo)" else "3-Phase Game Flow",
      style = MaterialTheme.typography.labelLarge,
      fontWeight = FontWeight.Bold,
    )
    Spacer(modifier = Modifier.height(6.dp))
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
      JunglePhaseRow(
        phase = if (isTh) "ต้นเกม" else "Early",
        color = AdvantageEmerald,
        text = if (isTh) guide.earlyFlowTh else guide.earlyFlowEn,
      )
      JunglePhaseRow(
        phase = if (isTh) "กลางเกม" else "Mid",
        color = WarningAmber,
        text = if (isTh) guide.midFlowTh else guide.midFlowEn,
      )
      JunglePhaseRow(
        phase = if (isTh) "ท้ายเกม" else "Late",
        color = SkillViolet,
        text = if (isTh) guide.lateFlowTh else guide.lateFlowEn,
      )
    }
  }
}

@Composable
private fun JungleInfoBlock(label: String, body: String) {
  val palette = LocalRiftPalette.current
  Column(
    modifier =
      Modifier.fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .background(palette.surfaceHigh.copy(alpha = 0.45f))
        .padding(8.dp)
  ) {
    Text(text = label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = palette.primary)
    Text(text = body, style = MaterialTheme.typography.bodySmall, color = palette.textPrimary)
  }
}

@Composable
private fun JunglePhaseRow(phase: String, color: androidx.compose.ui.graphics.Color, text: String) {
  Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
    Surface(color = color.copy(alpha = 0.16f), shape = RoundedCornerShape(6.dp), modifier = Modifier.width(64.dp)) {
      Text(
        text = phase,
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        color = color,
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(vertical = 4.dp),
      )
    }
    Spacer(modifier = Modifier.width(8.dp))
    Text(
      text = text,
      style = MaterialTheme.typography.bodySmall,
      color = LocalRiftPalette.current.textSecondary,
      modifier = Modifier.weight(1f),
    )
  }
}

// ============================================================================
// A2 — Explicit "Replace X → Y" Situational Item & Rune Swaps
// ============================================================================

@Composable
fun SituationalSwapsCard(
  champion: ChampionData,
  laneLoadout: ResolvedLaneLoadout,
  itemMap: Map<String, ItemData>,
  runeMap: Map<String, RuneData>,
  lang: AppLanguage,
  onInspectItem: (ItemData) -> Unit,
  onInspectRune: (RuneData) -> Unit,
) {
  val palette = LocalRiftPalette.current
  val isTh = lang == AppLanguage.TH
  val itemSwaps = remember(champion.id, laneLoadout) { SituationalSwapResolver.itemSwapsFor(champion, laneLoadout) }
  val runeSwaps = remember(champion.id, laneLoadout) { SituationalSwapResolver.runeSwapsFor(champion, laneLoadout) }

  HextechCard(
    accentColor = WarningAmber,
    modifier = Modifier.fillMaxWidth().testTag("detail_situational_swaps_card"),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(Icons.Default.SwapHoriz, contentDescription = null, tint = WarningAmber, modifier = Modifier.size(20.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text =
          if (isTh) "การสลับไอเทม & รูนตามสถานการณ์ (ถอด → ใส่)"
          else "Situational Swaps (Replace → With)",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }
    Spacer(modifier = Modifier.height(8.dp))
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      itemSwaps.forEach { swap ->
        val removeItem = itemMap[swap.removeItemId]
        val putItem = itemMap[swap.putItemId] ?: return@forEach
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(8.dp))
              .background(palette.surfaceHigh.copy(alpha = 0.45f))
              .padding(8.dp)
        ) {
          Text(
            text = if (isTh) "${swap.conditionTh} • ${swap.replaceSlotLabelTh}" else "${swap.conditionEn} • ${swap.replaceSlotLabelEn}",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = WarningAmber,
          )
          Spacer(modifier = Modifier.height(4.dp))
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (removeItem != null) {
              ItemIconSlot(
                item = removeItem,
                language = lang,
                onClick = { onInspectItem(removeItem) },
                size = 32.dp,
                showCost = false,
              )
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp), tint = palette.textSecondary)
            ItemIconSlot(
              item = putItem,
              language = lang,
              onClick = { onInspectItem(putItem) },
              size = 32.dp,
              showCost = false,
            )
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text =
                  if (removeItem != null) "${removeItem.displayName(lang)} → ${putItem.displayName(lang)}"
                  else putItem.displayName(lang),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Text(
                text = if (isTh) swap.reasonTh else swap.reasonEn,
                style = MaterialTheme.typography.bodySmall,
                color = palette.textSecondary,
              )
            }
          }
        }
      }
    }

    val validRuneSwaps = runeSwaps.filter { runeMap[it.putRuneId] != null }
    if (validRuneSwaps.isNotEmpty()) {
      Spacer(modifier = Modifier.height(10.dp))
      HorizontalDivider(color = palette.outline.copy(alpha = 0.4f))
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = if (isTh) "สลับรูน (Keystone / Minor Swap)" else "Rune Swaps (Keystone / Minor)",
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
      )
      Spacer(modifier = Modifier.height(6.dp))
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        validRuneSwaps.forEach { rSwap ->
          val oldR = runeMap[rSwap.removeRuneId]
          val newR = runeMap[rSwap.putRuneId] ?: return@forEach
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(palette.surfaceHigh.copy(alpha = 0.4f))
                .clickable { onInspectRune(newR) }
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            if (oldR != null) {
              RuneIconSlot(
                rune = oldR,
                language = lang,
                onClick = { onInspectRune(oldR) },
                size = 28.dp,
                showLabel = false,
              )
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(14.dp))
            RuneIconSlot(
              rune = newR,
              language = lang,
              onClick = { onInspectRune(newR) },
              size = 28.dp,
              showLabel = false,
            )
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "${rSwap.slotLabelEn}: ${oldR?.displayName(lang) ?: rSwap.removeRuneId} → ${newR.displayName(lang)}",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = if (isTh) rSwap.conditionTh else rSwap.conditionEn,
                style = MaterialTheme.typography.bodySmall,
                color = palette.textSecondary,
              )
            }
          }
        }
      }
    }
  }
}

// ============================================================================
// B4 — Base Stats Lv.1 vs Lv.15 Toggle
// ============================================================================

@Composable
fun BaseStatsToggleCard(champion: ChampionData, lang: AppLanguage) {
  val palette = LocalRiftPalette.current
  val isTh = lang == AppLanguage.TH
  var level by remember { mutableIntStateOf(1) }
  val stats = remember(champion.id, level) { BaseStatsEstimator.estimate(champion, level) }

  HextechCard(
    accentColor = ArcaneCyan,
    modifier = Modifier.fillMaxWidth().testTag("detail_base_stats_card"),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = if (isTh) "สเตตัสพื้นฐาน (Lv.1 / Lv.15)" else "Base Stats (Lv.1 / Lv.15)",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = if (isTh) "ค่าประมาณตามสายพลังและบทบาท" else "Estimated baseline by role & profile",
          style = MaterialTheme.typography.labelSmall,
          color = palette.textSecondary,
        )
      }
      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        FilterChip(
          selected = level == 1,
          onClick = { level = 1 },
          label = { Text("Lv.1") },
          modifier = Modifier.testTag("stats_toggle_lv1"),
        )
        FilterChip(
          selected = level == 15,
          onClick = { level = 15 },
          label = { Text("Lv.15") },
          modifier = Modifier.testTag("stats_toggle_lv15"),
        )
      }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      StatMiniCell("HP", "${stats.hp}", Modifier.weight(1f))
      StatMiniCell("Armor", "${stats.armor}", Modifier.weight(1f))
      StatMiniCell("MR", "${stats.mr}", Modifier.weight(1f))
    }
    Spacer(modifier = Modifier.height(6.dp))
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      StatMiniCell("AD", "${stats.ad}", Modifier.weight(1f))
      StatMiniCell("AS", stats.attackSpeed, Modifier.weight(1f))
      StatMiniCell("MS", "${stats.moveSpeed}", Modifier.weight(1f))
    }
  }
}

@Composable
private fun StatMiniCell(label: String, value: String, modifier: Modifier = Modifier) {
  val palette = LocalRiftPalette.current
  Column(
    modifier =
      modifier
        .clip(RoundedCornerShape(8.dp))
        .background(palette.surfaceHigh.copy(alpha = 0.5f))
        .padding(vertical = 8.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Text(text = label, style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
    Text(text = value, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = palette.textPrimary)
  }
}

// ============================================================================
// A4 — Champion Patch History (Tappable → Full Text Box Dialog!)
// ============================================================================

@Composable
fun ChampionPatchHistoryCard(
  items: List<ChampionPatchHistoryItem>,
  championName: String,
  lang: AppLanguage,
) {
  val palette = LocalRiftPalette.current
  val isTh = lang == AppLanguage.TH
  var selected by remember { mutableStateOf<ChampionPatchHistoryItem?>(null) }

  HextechCard(
    accentColor = SkillViolet,
    modifier = Modifier.fillMaxWidth().testTag("detail_patch_history_card"),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(Icons.Default.History, contentDescription = null, tint = SkillViolet, modifier = Modifier.size(20.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = if (isTh) "ประวัติการปรับแพตช์ (แตะเพื่ออ่านฉบับเต็ม)" else "Patch History (Tap for full details)",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }
    Spacer(modifier = Modifier.height(8.dp))
    if (items.isEmpty()) {
      Text(
        text =
          if (isTh) "ยังไม่มีบันทึกการปรับเปลี่ยนล่าสุดสำหรับ $championName ในคลังแพตช์ปัจจุบัน"
          else "No recent patch entries recorded for $championName in the current local pack.",
        style = MaterialTheme.typography.bodySmall,
        color = palette.textSecondary,
      )
    } else {
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        items.forEachIndexed { idx, entry ->
          val badgeColor =
            when (entry.changeType) {
              PatchChangeType.BUFF -> AdvantageEmerald
              PatchChangeType.NERF -> ThreatCrimson
              else -> WarningAmber
            }
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(palette.surfaceHigh.copy(alpha = 0.5f))
                .clickable { selected = entry }
                .padding(10.dp)
                .testTag("patch_history_item_$idx"),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Surface(color = badgeColor.copy(alpha = 0.16f), shape = RoundedCornerShape(6.dp)) {
              Text(
                text = entry.changeType.name,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = badgeColor,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
              )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "Patch ${entry.patchVersion} • ${entry.targetName}",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Text(
                text = if (isTh) entry.detailTh else entry.detailEn,
                style = MaterialTheme.typography.bodySmall,
                color = palette.textSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }
    }
  }

  selected?.let { entry ->
    AlertDialog(
      onDismissRequest = { selected = null },
      title = {
        Text(
          text = "Patch ${entry.patchVersion} • ${entry.targetName}",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
      },
      text = {
        Column(modifier = Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "${entry.changeType.name} • ${entry.releaseDate} • ${entry.sourceLabel}",
            style = MaterialTheme.typography.labelSmall,
            color = palette.primary,
          )
          Surface(
            color = palette.surfaceHigh.copy(alpha = 0.65f),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Text(
              text = if (isTh) entry.detailTh else entry.detailEn,
              style = MaterialTheme.typography.bodyMedium,
              color = palette.textPrimary,
              modifier = Modifier.padding(12.dp),
            )
          }
          if (entry.summaryTh.isNotBlank() || entry.summaryEn.isNotBlank()) {
            Text(
              text = if (isTh) "สรุปแพตช์: ${entry.summaryTh}" else "Patch summary: ${entry.summaryEn}",
              style = MaterialTheme.typography.bodySmall,
              color = palette.textSecondary,
            )
          }
        }
      },
      confirmButton = {
        TextButton(onClick = { selected = null }) {
          Text(if (isTh) "ปิด" else "Close")
        }
      },
    )
  }
}

// ============================================================================
// C4 — Curated Video Guide Links (featuring youtube.com/@lolegacy)
// ============================================================================

@Composable
fun ChampionVideoGuidesCard(champion: ChampionData, lang: AppLanguage) {
  val context = LocalContext.current
  val palette = LocalRiftPalette.current
  val isTh = lang == AppLanguage.TH
  val links = remember(champion.id) { VideoGuideLinks.linksFor(champion) }

  HextechCard(
    accentColor = ThreatCrimson,
    modifier = Modifier.fillMaxWidth().testTag("detail_video_guides_card"),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(Icons.Default.PlayCircle, contentDescription = null, tint = ThreatCrimson, modifier = Modifier.size(20.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = if (isTh) "วิดีโอสอนคอมโบ & เกมเพลย์ (YouTube)" else "Video Combos & Gameplay (YouTube)",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }
    Spacer(modifier = Modifier.height(8.dp))
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
      links.forEachIndexed { idx, link ->
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(8.dp))
              .background(palette.surfaceHigh.copy(alpha = 0.5f))
              .clickable {
                runCatching {
                  context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(link.url)))
                }
              }
              .padding(10.dp)
              .testTag("video_guide_link_$idx"),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = if (isTh) link.titleTh else link.titleEn,
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = palette.textPrimary,
            )
            Text(
              text = if (isTh) link.subtitleTh else link.subtitleEn,
              style = MaterialTheme.typography.bodySmall,
              color = palette.textSecondary,
            )
          }
          Spacer(modifier = Modifier.width(8.dp))
          Icon(
            Icons.AutoMirrored.Filled.OpenInNew,
            contentDescription = null,
            tint = ThreatCrimson,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}
