package com.riftwise.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.data.model.ChampionData
import com.riftwise.app.data.model.MetaTrendMover
import com.riftwise.app.data.model.MetaTrendsBuilder
import com.riftwise.app.data.model.ObjectiveTimersGuide
import com.riftwise.app.data.model.PatchNoteData
import com.riftwise.app.data.model.PatchRoadmapSchedule
import com.riftwise.app.ui.components.HextechCard
import com.riftwise.app.ui.theme.AdvantageEmerald
import com.riftwise.app.ui.theme.ArcaneCyan
import com.riftwise.app.ui.theme.LocalRiftPalette
import com.riftwise.app.ui.theme.ThreatCrimson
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
              .background(palette.surfaceHigh.copy(alpha = 0.5f))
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
              .background(palette.surfaceHigh.copy(alpha = 0.5f))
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

// ============================================================================
// B1 — Meta Trends (Rising / Falling Movers)
// ============================================================================

@Composable
fun MetaTrendsMoversCard(
  champions: List<ChampionData>,
  patchNotes: List<PatchNoteData>,
  lang: AppLanguage,
  onOpenChampionDetail: (String) -> Unit = {},
  modifier: Modifier = Modifier,
) {
  val palette = LocalRiftPalette.current
  val isTh = lang == AppLanguage.TH
  val snapshot =
    remember(champions, patchNotes) {
      MetaTrendsBuilder.build(champions = champions, patchNotes = patchNotes, limit = 5)
    }
  if (snapshot.rising.isEmpty() && snapshot.falling.isEmpty()) return

  HextechCard(
    accentColor = AdvantageEmerald,
    modifier = modifier.fillMaxWidth().testTag("meta_trends_movers_card"),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(
        Icons.Default.KeyboardArrowUp,
        contentDescription = null,
        tint = AdvantageEmerald,
        modifier = Modifier.size(20.dp),
      )
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = if (isTh) "แนวโน้มเมต้า (Rising / Falling)" else "Meta Trends (Rising / Falling)",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }
    Spacer(modifier = Modifier.height(2.dp))
    Text(
      text =
        if (isTh) "คำนวณจาก Win/Pick/Ban Rate ปัจจุบันร่วมกับสัญญาณบัฟ/เนิร์ฟแพตช์ล่าสุด"
        else "Computed from current WR/PR/BR combined with latest patch buff/nerf signals.",
      style = MaterialTheme.typography.bodySmall,
      color = palette.textSecondary,
    )

    if (snapshot.rising.isNotEmpty()) {
      Spacer(modifier = Modifier.height(10.dp))
      Text(
        text = if (isTh) "▲ มาแรง (Rising)" else "▲ Rising",
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = AdvantageEmerald,
      )
      Spacer(modifier = Modifier.height(6.dp))
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        snapshot.rising.forEach { mover ->
          MetaTrendRow(
            mover = mover,
            isRising = true,
            isTh = isTh,
            onClick = { onOpenChampionDetail(mover.champion.id) },
          )
        }
      }
    }

    if (snapshot.falling.isNotEmpty()) {
      Spacer(modifier = Modifier.height(12.dp))
      Text(
        text = if (isTh) "▼ ชะลอตัว (Falling)" else "▼ Falling",
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = ThreatCrimson,
      )
      Spacer(modifier = Modifier.height(6.dp))
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        snapshot.falling.forEach { mover ->
          MetaTrendRow(
            mover = mover,
            isRising = false,
            isTh = isTh,
            onClick = { onOpenChampionDetail(mover.champion.id) },
          )
        }
      }
    }
  }
}

@Composable
private fun MetaTrendRow(
  mover: MetaTrendMover,
  isRising: Boolean,
  isTh: Boolean,
  onClick: () -> Unit,
) {
  val palette = LocalRiftPalette.current
  val accent = if (isRising) AdvantageEmerald else ThreatCrimson
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .background(palette.surfaceHigh.copy(alpha = 0.5f))
        .clickable(onClick = onClick)
        .padding(horizontal = 10.dp, vertical = 8.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Icon(
      imageVector = if (isRising) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
      contentDescription = null,
      tint = accent,
      modifier = Modifier.size(18.dp),
    )
    Spacer(modifier = Modifier.width(6.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = if (isTh) mover.champion.nameTh.ifBlank { mover.champion.nameEn } else mover.champion.nameEn,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = palette.textPrimary,
      )
      Text(
        text = if (isTh) mover.reasonTh else mover.reasonEn,
        style = MaterialTheme.typography.bodySmall,
        color = palette.textSecondary,
      )
    }
    Surface(color = accent.copy(alpha = 0.16f), shape = RoundedCornerShape(6.dp)) {
      val sign = if (mover.momentumScore >= 0) "+" else ""
      Text(
        text = "$sign${mover.momentumScore}",
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        color = accent,
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
      )
    }
  }
}
