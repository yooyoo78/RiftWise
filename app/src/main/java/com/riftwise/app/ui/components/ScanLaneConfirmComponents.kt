package com.riftwise.app.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.data.model.ChampionData
import com.riftwise.app.data.model.Lane
import com.riftwise.app.domain.ScanLaneAssignment
import com.riftwise.app.domain.ScanLaneSource
import com.riftwise.app.ui.theme.AdvantageEmerald
import com.riftwise.app.ui.theme.LocalRiftPalette
import com.riftwise.app.ui.theme.ThreatCrimson
import com.riftwise.app.ui.theme.WarningAmber
import com.riftwise.app.ui.theme.minimalSurfaceBorder

private fun t(lang: AppLanguage, th: String, en: String) = if (lang == AppLanguage.TH) th else en

/** Short bilingual lane label for tight overlay/sheet rows. */
fun Lane.shortLabel(lang: AppLanguage): String =
  when (this) {
    Lane.BARON -> t(lang, "บารอน", "Baron")
    Lane.JUNGLE -> t(lang, "ป่า", "Jungle")
    Lane.MID -> t(lang, "กลาง", "Mid")
    Lane.DRAGON -> t(lang, "มังกร", "Dragon")
    Lane.SUPPORT -> t(lang, "ซัพ", "Sup")
  }

/**
 * Pre-capture lane picker: five lane buttons with the last-used lane preselected. [onPickLane] is
 * called on every tap (callers select the lane and, when capture is ready, start it right away).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScanLanePicker(
  selected: Lane?,
  language: AppLanguage,
  onPickLane: (Lane) -> Unit,
  modifier: Modifier = Modifier,
  tagPrefix: String = "scan_lane",
) {
  val palette = LocalRiftPalette.current
  FlowRow(
    modifier = modifier.fillMaxWidth().testTag("${tagPrefix}_picker"),
    horizontalArrangement = Arrangement.spacedBy(5.dp),
    verticalArrangement = Arrangement.spacedBy(5.dp),
  ) {
    Lane.entries.forEach { lane ->
      val sel = lane == selected
      Surface(
        onClick = { onPickLane(lane) },
        shape = RoundedCornerShape(8.dp),
        color = if (sel) palette.primary.copy(alpha = 0.22f) else palette.surfaceHigh,
        border = minimalSurfaceBorder(if (sel) palette.primaryBright else null),
        modifier = Modifier.testTag("${tagPrefix}_${lane.name}"),
      ) {
        Text(
          text = lane.shortLabel(language),
          style = MaterialTheme.typography.labelMedium,
          fontWeight = if (sel) FontWeight.Bold else FontWeight.Medium,
          color = if (sel) palette.primaryBright else palette.textSecondary,
          maxLines = 1,
          modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
        )
      }
    }
  }
}

/**
 * Post-scan confirm screen: my champion + my lane, up to 4 allies and 5 enemies with their guessed
 * lanes. Every lane is editable by tap; nothing is sent until [onConfirm].
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScanConfirmPanel(
  myChampion: ChampionData?,
  allies: List<ChampionData>,
  enemies: List<ChampionData>,
  assignment: ScanLaneAssignment,
  language: AppLanguage,
  onSetMyLane: (Lane) -> Unit,
  onSetMyChampion: (ChampionData) -> Unit,
  onSetAllyLane: (String, Lane?) -> Unit,
  onSetEnemyLane: (String, Lane?) -> Unit,
  onRemoveAlly: (String) -> Unit,
  onRemoveEnemy: (String) -> Unit,
  onConfirm: () -> Unit,
  onDiscard: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val palette = LocalRiftPalette.current
  val otherAllies = allies.filter { it.id != myChampion?.id }.take(4)

  Surface(
    shape = RoundedCornerShape(14.dp),
    color = palette.surface,
    border = minimalSurfaceBorder(WarningAmber, width = 1.4.dp),
    modifier = modifier.fillMaxWidth().testTag("scan_confirm_panel"),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(11.dp),
      verticalArrangement = Arrangement.spacedBy(7.dp),
    ) {
      Text(
        text = t(language, "ตรวจสอบก่อนส่ง", "Check before sending"),
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = WarningAmber,
      )
      Text(
        text = t(language, "แตะเลนเพื่อแก้ แล้วกดยืนยัน", "Tap a lane to fix it, then confirm"),
        style = MaterialTheme.typography.labelSmall,
        color = palette.textSecondary,
      )

      // Me + my lane (user choice always wins over the AI guess)
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier.fillMaxWidth().testTag("scan_confirm_me"),
      ) {
        if (myChampion != null) {
          Box(modifier = Modifier.border(1.4.dp, AdvantageEmerald, CircleShape).padding(1.dp)) {
            ChampionCrestAvatar(champion = myChampion, size = 24.dp)
          }
        }
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = myChampion?.displayName(language) ?: t(language, "ยังไม่รู้ตัวเรา", "Your champion: unknown"),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = palette.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text =
              when (assignment.myLaneSource) {
                ScanLaneSource.USER -> t(language, "เลนของฉัน (คุณเลือก)", "My lane (your pick)")
                ScanLaneSource.AI -> t(language, "เลนของฉัน (AI เดา)", "My lane (AI guess)")
                ScanLaneSource.CHAMPION_DEFAULT -> t(language, "เลนของฉัน (เดาจากตัว)", "My lane (guessed)")
                ScanLaneSource.NONE -> t(language, "เลือกเลนของฉัน", "Pick my lane")
              },
            style = MaterialTheme.typography.labelSmall,
            color = if (assignment.myLane == null) ThreatCrimson else palette.textSecondary,
          )
        }
      }
      ScanLanePicker(
        selected = assignment.myLane,
        language = language,
        onPickLane = onSetMyLane,
        tagPrefix = "scan_confirm_my_lane",
      )

      if (otherAllies.isNotEmpty()) {
        Text(
          text = t(language, "ฝั่งเรา (แตะชื่อ = ตัวฉัน)", "Allies (tap name = me)"),
          style = MaterialTheme.typography.labelMedium,
          fontWeight = FontWeight.Bold,
          color = AdvantageEmerald,
        )
        otherAllies.forEach { ally ->
          ConfirmChampionRow(
            champion = ally,
            lane = assignment.allyLaneOf(ally.id),
            blockedLane = assignment.myLane,
            teamColor = AdvantageEmerald,
            language = language,
            tag = "scan_confirm_ally_${ally.id}",
            onTapName = { onSetMyChampion(ally) },
            onSetLane = { onSetAllyLane(ally.id, it) },
            onRemove = { onRemoveAlly(ally.id) },
          )
        }
      }

      Text(
        text = t(language, "ฝั่งตรงข้าม (${enemies.size}/5)", "Enemies (${enemies.size}/5)"),
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = ThreatCrimson,
      )
      if (enemies.isEmpty()) {
        Text(
          text = t(language, "ไม่พบศัตรู ลองแคปใหม่", "No enemies found, try again"),
          style = MaterialTheme.typography.labelSmall,
          color = palette.textSecondary,
        )
      }
      enemies.take(5).forEach { enemy ->
        ConfirmChampionRow(
          champion = enemy,
          lane = assignment.enemyLaneOf(enemy.id),
          blockedLane = null,
          teamColor = ThreatCrimson,
          language = language,
          tag = "scan_confirm_enemy_${enemy.id}",
          onTapName = null,
          onSetLane = { onSetEnemyLane(enemy.id, it) },
          onRemove = { onRemoveEnemy(enemy.id) },
        )
      }

      val missing = assignment.unassignedAllyIds.size + assignment.unassignedEnemyIds.size
      if (missing > 0) {
        Text(
          text = t(language, "ยังไม่มีเลน $missing ตัว (แตะ ? เพื่อเลือก)", "$missing without a lane (tap ? to set)"),
          style = MaterialTheme.typography.labelSmall,
          color = WarningAmber,
          modifier = Modifier.testTag("scan_confirm_missing_lanes"),
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        OutlinedButton(
          onClick = onDiscard,
          border = minimalSurfaceBorder(palette.outline),
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
          modifier = Modifier.weight(1f).testTag("scan_confirm_discard"),
        ) {
          Text(
            text = t(language, "ทิ้ง", "Discard"),
            style = MaterialTheme.typography.labelMedium,
            color = palette.textSecondary,
            maxLines = 1,
          )
        }
        Button(
          onClick = onConfirm,
          enabled = assignment.canConfirm,
          colors =
            ButtonDefaults.buttonColors(containerColor = AdvantageEmerald, contentColor = Color(0xFF03170D)),
          contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
          modifier = Modifier.weight(2f).testTag("scan_confirm_button"),
        ) {
          Text(
            text = t(language, "ยืนยัน ส่งเข้า 1v5/Draft/โค้ช", "Confirm → 1v5/Draft/Coach"),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ConfirmChampionRow(
  champion: ChampionData,
  lane: Lane?,
  blockedLane: Lane?,
  teamColor: Color,
  language: AppLanguage,
  tag: String,
  onTapName: (() -> Unit)?,
  onSetLane: (Lane?) -> Unit,
  onRemove: () -> Unit,
) {
  val palette = LocalRiftPalette.current
  var editing by remember(champion.id) { mutableStateOf(false) }
  Column(modifier = Modifier.fillMaxWidth().testTag(tag), verticalArrangement = Arrangement.spacedBy(4.dp)) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Box(modifier = Modifier.border(1.dp, teamColor, CircleShape).padding(1.dp)) {
        ChampionCrestAvatar(champion = champion, size = 20.dp)
      }
      Text(
        text = champion.displayName(language),
        style = MaterialTheme.typography.labelMedium,
        color = palette.textPrimary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier =
          Modifier.weight(1f).then(
            if (onTapName != null) Modifier.testTag("${tag}_name") else Modifier
          ),
      )
      if (onTapName != null) {
        Surface(
          onClick = onTapName,
          shape = RoundedCornerShape(7.dp),
          color = palette.surfaceHigh,
          modifier = Modifier.testTag("${tag}_set_me"),
        ) {
          Text(
            text = t(language, "ตัวฉัน", "Me"),
            style = MaterialTheme.typography.labelSmall,
            color = AdvantageEmerald,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
          )
        }
      }
      Surface(
        onClick = { editing = !editing },
        shape = RoundedCornerShape(7.dp),
        color = if (lane == null) WarningAmber.copy(alpha = 0.18f) else palette.surfaceHigh,
        border = minimalSurfaceBorder(if (lane == null) WarningAmber else palette.primary),
        modifier = Modifier.testTag("${tag}_lane"),
      ) {
        Text(
          text = lane?.shortLabel(language) ?: "?",
          style = MaterialTheme.typography.labelSmall,
          fontWeight = FontWeight.Bold,
          color = if (lane == null) WarningAmber else palette.primaryBright,
          maxLines = 1,
          modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
        )
      }
      Surface(
        onClick = onRemove,
        shape = CircleShape,
        color = palette.surfaceHigh,
        modifier = Modifier.size(24.dp).testTag("${tag}_remove"),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            Icons.Default.Close,
            contentDescription = t(language, "ลบ", "Remove"),
            tint = palette.textMuted,
            modifier = Modifier.size(13.dp),
          )
        }
      }
    }
    if (editing) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.fillMaxWidth().padding(start = 28.dp),
      ) {
        Lane.entries.filter { it != blockedLane }.forEach { option ->
          val sel = option == lane
          Surface(
            onClick = {
              onSetLane(option)
              editing = false
            },
            shape = RoundedCornerShape(7.dp),
            color = if (sel) palette.primary.copy(alpha = 0.22f) else palette.surfaceHigh,
            border = minimalSurfaceBorder(if (sel) palette.primaryBright else null),
            modifier = Modifier.testTag("${tag}_pick_${option.name}"),
          ) {
            Text(
              text = option.shortLabel(language),
              style = MaterialTheme.typography.labelSmall,
              color = if (sel) palette.primaryBright else palette.textSecondary,
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
            )
          }
        }
        if (lane != null) {
          Surface(
            onClick = {
              onSetLane(null)
              editing = false
            },
            shape = RoundedCornerShape(7.dp),
            color = palette.surfaceHigh,
            modifier = Modifier.testTag("${tag}_pick_none"),
          ) {
            Text(
              text = "?",
              style = MaterialTheme.typography.labelSmall,
              color = palette.textMuted,
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
            )
          }
        }
      }
    }
  }
}
