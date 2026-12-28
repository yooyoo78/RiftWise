package com.riftwise.app.overlay

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.riftwise.app.data.local.UserPreferences
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.data.model.LaneDifficulty
import com.riftwise.app.domain.EnemyMatchupAnalysis
import com.riftwise.app.ui.components.ChampionCrestAvatar
import com.riftwise.app.ui.components.ItemIconSlot
import com.riftwise.app.ui.components.RuneIconSlot
import com.riftwise.app.ui.theme.AdvantageEmerald
import com.riftwise.app.ui.theme.ArcaneCyan
import com.riftwise.app.ui.theme.LocalRiftPalette
import com.riftwise.app.ui.theme.ThreatCrimson
import com.riftwise.app.ui.theme.WarningAmber
import com.riftwise.app.ui.theme.minimalSurfaceBorder
import com.riftwise.app.ui.viewmodel.AnalyzerUiState

/** Same verdict colors the full-app 1v5 Analyzer uses for its matchup cards. */
internal fun overlayVerdictColor(verdict: LaneDifficulty): Color =
  when (verdict) {
    LaneDifficulty.EASY -> AdvantageEmerald
    LaneDifficulty.HARD -> ThreatCrimson
    LaneDifficulty.SKILL -> WarningAmber
    LaneDifficulty.EVEN -> ArcaneCyan
  }

/**
 * Tab "1v5": compact read-out of the full-app 1v5 Analyzer. All values come straight from
 * [AnalyzerUiState] (MatchupCounterEngine + SmartItemEngine); nothing is recomputed here.
 */
@Composable
fun OverlayOneVFiveCard(
  state: AnalyzerUiState,
  preferences: UserPreferences,
  onGoToScan: () -> Unit,
  onOpenFullAnalyzer: () -> Unit,
) {
  val palette = LocalRiftPalette.current
  val lang = preferences.language
  val myChamp = state.selectedChampion
  val laneLabel = if (lang == AppLanguage.TH) state.selectedLane.labelTh else state.selectedLane.labelEn

  Column(
    modifier =
      Modifier.fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(12.dp)
        .testTag("overlay_1v5_card"),
    verticalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    if (myChamp == null || state.selectedEnemies.isEmpty()) {
      ExpandableOverlayCard(
        title = overlayText(lang, "ยังไม่มีข้อมูล 1v5", "No 1v5 data yet"),
        summary =
          overlayText(
            lang,
            "สแกนหน้าเลือกตัวหรือหน้าโหลดเกม เพื่อใส่ตัวเรา เลน และศัตรู 5 ตัว",
            "Scan champ select or the loading screen to fill your champion, lane and 5 enemies.",
          ),
        language = lang,
        collapsedMaxLines = 3,
        tag = "overlay_1v5_empty",
      )
      Button(
        onClick = onGoToScan,
        colors =
          ButtonDefaults.buttonColors(containerColor = palette.primary, contentColor = palette.onPrimary),
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
        modifier = Modifier.fillMaxWidth().testTag("overlay_1v5_go_scan"),
      ) {
        Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(16.dp))
        Text(
          text = overlayText(lang, " ไปที่สแกน", " Go to Scan"),
          style = MaterialTheme.typography.labelMedium,
          fontWeight = FontWeight.Bold,
          maxLines = 1,
        )
      }
      OpenFullAnalyzerButton(lang = lang, onClick = onOpenFullAnalyzer)
      return@Column
    }

    // Me + lane
    Row(
      modifier = Modifier.fillMaxWidth().testTag("overlay_1v5_header"),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Box(modifier = Modifier.border(1.2.dp, AdvantageEmerald, CircleShape).padding(1.dp)) {
        ChampionCrestAvatar(champion = myChamp, size = 26.dp)
      }
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = myChamp.displayName(lang),
          style = MaterialTheme.typography.labelLarge,
          fontWeight = FontWeight.Bold,
          color = palette.textPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Text(
          text = overlayText(lang, "เลน: $laneLabel", "Lane: $laneLabel"),
          style = MaterialTheme.typography.labelSmall,
          color = palette.textSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
      Text(
        text = "vs ${state.selectedEnemies.size}",
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.ExtraBold,
        color = ThreatCrimson,
      )
    }

    // 5 enemies: danger level + one-line tip (tap for details)
    state.enemyMatchups.take(5).forEach { matchup -> OneVFiveEnemyRow(matchup = matchup, lang = lang) }

    // First 3 counter items + main rune
    val build = state.smartBuild
    if (build != null) {
      val firstItems = build.prioritizedItems.take(3)
      val rune = build.keystone
      val summary =
        buildString {
          append(firstItems.mapIndexed { i, e -> "${i + 1}. ${e.item.displayName(lang)}" }.joinToString("  "))
          if (rune != null) {
            if (isNotEmpty()) append("\n")
            append(overlayText(lang, "รูนหลัก: ", "Rune: ") + rune.displayName(lang))
          }
        }
      ExpandableOverlayCard(
        title = overlayText(lang, "ไอเทมแก้ทาง 3 ชิ้นแรก + รูน", "First 3 counter items + rune"),
        summary = summary,
        language = lang,
        accent = palette.primaryBright,
        borderColor = palette.primary,
        tag = "overlay_1v5_build",
        alwaysVisibleContent = {
          Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            firstItems.forEach { entry ->
              ItemIconSlot(
                item = entry.item,
                size = 32.dp,
                accentColor = if (entry.isAdapted) palette.secondary else palette.outline,
                showCost = false,
                showName = false,
                language = lang,
                modifier = Modifier.testTag("overlay_1v5_item_${entry.item.id}"),
                onClick = {},
              )
            }
            if (rune != null) {
              RuneIconSlot(
                rune = rune,
                size = 30.dp,
                showLabel = false,
                language = lang,
                modifier = Modifier.testTag("overlay_1v5_rune_${rune.id}"),
                onClick = {},
              )
            }
          }
        },
        expandedContent = {
          firstItems.forEach { entry ->
            Text(
              text = "${entry.item.displayName(lang)}: ${entry.reason(lang)}",
              style = MaterialTheme.typography.bodySmall,
              color = palette.textSecondary,
            )
          }
        },
      )
    }

    OpenFullAnalyzerButton(lang = lang, onClick = onOpenFullAnalyzer)
  }
}

@Composable
private fun OneVFiveEnemyRow(matchup: EnemyMatchupAnalysis, lang: AppLanguage) {
  val palette = LocalRiftPalette.current
  val color = overlayVerdictColor(matchup.verdict)
  val verdictLabel = if (lang == AppLanguage.TH) matchup.verdict.labelTh else matchup.verdict.labelEn
  ExpandableOverlayCard(
    title = matchup.enemy.displayName(lang),
    summary = matchup.tacticalTip(lang),
    language = lang,
    accent = palette.textPrimary,
    borderColor = color.copy(alpha = 0.6f),
    collapsedMaxLines = 1,
    tag = "overlay_1v5_enemy_${matchup.enemy.id}",
    leading = { ChampionCrestAvatar(champion = matchup.enemy, size = 22.dp) },
    trailing = {
      Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.16f),
        border = minimalSurfaceBorder(color),
        modifier = Modifier.testTag("overlay_1v5_danger_${matchup.enemy.id}"),
      ) {
        Text(
          text = "$verdictLabel ${matchup.threatScore}",
          style = MaterialTheme.typography.labelSmall,
          fontWeight = FontWeight.Bold,
          color = color,
          maxLines = 1,
          modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
        )
      }
    },
    expandedContent = {
      Text(
        text = overlayText(lang, "สกิลอันตราย: ", "Danger: ") + matchup.dangerAbilities(lang),
        style = MaterialTheme.typography.bodySmall,
        color = WarningAmber,
      )
      Text(
        text = overlayText(lang, "จังหวะระวัง: ", "Spike: ") + matchup.keySpike(lang),
        style = MaterialTheme.typography.bodySmall,
        color = palette.textSecondary,
      )
    },
  )
}

@Composable
private fun OpenFullAnalyzerButton(lang: AppLanguage, onClick: () -> Unit) {
  val palette = LocalRiftPalette.current
  OutlinedButton(
    onClick = onClick,
    border = minimalSurfaceBorder(palette.secondary),
    colors = ButtonDefaults.outlinedButtonColors(containerColor = palette.surfaceHigh),
    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
    modifier = Modifier.fillMaxWidth().testTag("overlay_1v5_open_full"),
  ) {
    Icon(
      Icons.AutoMirrored.Filled.OpenInNew,
      contentDescription = null,
      tint = palette.secondary,
      modifier = Modifier.size(15.dp),
    )
    Text(
      text = overlayText(lang, " เปิด 1v5 เต็มในแอป", " Open full 1v5 Analyzer"),
      style = MaterialTheme.typography.labelMedium,
      fontWeight = FontWeight.Bold,
      color = palette.secondary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}
