package com.riftwise.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.data.model.ObjectiveTimersGuide
import com.riftwise.app.data.model.PatchRoadmapSchedule
import com.riftwise.app.ui.components.HextechCard
import com.riftwise.app.ui.theme.AdvantageEmerald
import com.riftwise.app.ui.theme.ArcaneCyan
import com.riftwise.app.ui.theme.LocalRiftPalette
import com.riftwise.app.ui.theme.WarningAmber

// ============================================================================
// C1 — Wild Rift Map & Objective Timers Cheat Sheet
// ============================================================================

@Composable
fun ObjectiveTimersCard(lang: AppLanguage, modifier: Modifier = Modifier) {
  val palette = LocalRiftPalette.current
  val isTh = lang == AppLanguage.TH

  HextechCard(
    accentColor = ArcaneCyan,
    modifier = modifier.fillMaxWidth().testTag("meta_objective_timers_card"),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(Icons.Default.Timer, contentDescription = null, tint = ArcaneCyan, modifier = Modifier.size(20.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = if (isTh) "ตารางเวลาออบเจกทีฟ (Map & Timers)" else "Map & Objective Timers",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }
    Spacer(modifier = Modifier.height(8.dp))
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
      ObjectiveTimersGuide.TIMERS.forEach { info ->
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(8.dp))
              .background(palette.surfaceVariant.copy(alpha = 0.5f))
              .padding(8.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = if (isTh) info.nameTh else info.nameEn,
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = palette.textPrimary,
            )
            Surface(color = ArcaneCyan.copy(alpha = 0.16f), shape = RoundedCornerShape(6.dp)) {
              Text(
                text =
                  if (info.respawn == "—") info.firstSpawn
                  else "${info.firstSpawn} • ↻${info.respawn}",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = ArcaneCyan,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
              )
            }
          }
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = if (isTh) info.tipTh else info.tipEn,
            style = MaterialTheme.typography.bodySmall,
            color = palette.textSecondary,
          )
        }
      }
    }
  }
}

// ============================================================================
// C2 — Patch Roadmap & Countdown
// ============================================================================

@Composable
fun PatchRoadmapCard(lang: AppLanguage, modifier: Modifier = Modifier) {
  val palette = LocalRiftPalette.current
  val isTh = lang == AppLanguage.TH

  HextechCard(
    accentColor = WarningAmber,
    modifier = modifier.fillMaxWidth().testTag("meta_patch_roadmap_card"),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = WarningAmber, modifier = Modifier.size(20.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = if (isTh) "ตารางแพตช์ถัดไป (Patch Roadmap)" else "Upcoming Patch Roadmap",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }
    Spacer(modifier = Modifier.height(8.dp))
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
      PatchRoadmapSchedule.UPCOMING.forEach { item ->
        val days = PatchRoadmapSchedule.daysUntil(item.dateIso)
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(8.dp))
              .background(palette.surfaceVariant.copy(alpha = 0.5f))
              .padding(10.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Patch ${item.version} • ${item.dateIso}",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = palette.textPrimary,
            )
            Text(
              text = if (isTh) item.noteTh else item.noteEn,
              style = MaterialTheme.typography.bodySmall,
              color = palette.textSecondary,
            )
          }
          val badgeColor = if (days in 1..21) AdvantageEmerald else WarningAmber
          Surface(color = badgeColor.copy(alpha = 0.16f), shape = RoundedCornerShape(6.dp)) {
            Text(
              text =
                when {
                  days > 0 -> if (isTh) "อีก $days วัน" else "in ${days}d"
                  days == 0L -> if (isTh) "วันนี้" else "Today"
                  else -> if (isTh) "ปล่อยแล้ว" else "Live"
                },
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = badgeColor,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
        }
      }
    }
  }
}
