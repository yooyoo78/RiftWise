package com.riftwise.app.overlay

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.riftwise.app.data.local.UserPreferences
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.data.model.ItemData
import com.riftwise.app.data.model.Lane
import com.riftwise.app.data.model.LaneDifficulty
import com.riftwise.app.data.model.RuneData
import com.riftwise.app.data.model.SpellData
import com.riftwise.app.ui.components.ChampionCrestAvatar
import com.riftwise.app.ui.components.ItemIconSlot
import com.riftwise.app.ui.components.RuneIconSlot
import com.riftwise.app.ui.components.SpellIconSlot
import com.riftwise.app.ui.theme.AdvantageEmerald
import com.riftwise.app.ui.theme.LocalRiftPalette
import com.riftwise.app.ui.theme.SkillViolet
import com.riftwise.app.ui.theme.ThreatCrimson
import com.riftwise.app.ui.theme.WarningAmber
import com.riftwise.app.ui.theme.minimalSurfaceBorder
import com.riftwise.app.ui.viewmodel.AnalyzerUiState

private enum class OverlayQuickEnemyPreset(
  val labelTh: String,
  val labelEn: String,
  val enemyIds: List<String>,
) {
  HEAL_BURST("ฮีลหนัก + เบิร์ส", "Heal + Burst", listOf("aatrox", "sylas", "zed", "jinx", "soraka")),
  TANK_CC("แทงค์ + CC", "Tank + CC", listOf("dr_mundo", "rammus", "yasuo", "kalista", "leona")),
  AP_BURST("เบิร์สเวทหนัก", "Heavy AP", listOf("malphite", "evelynn", "syndra", "kaisa", "lux")),
}

/**
 * Tab 3 (Bubble-Tailored): Enemy Threat Crest Strip + 3-Line Counter Callout + 6-Slot Build Icon Row
 * with inline 2-line tooltip (zero nested modal dialogs).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OverlayCounterBuildCard(
  state: AnalyzerUiState,
  preferences: UserPreferences,
  onToggleEnemy: (String) -> Unit,
  onApplyPresetEnemies: (List<String>) -> Unit,
  onClearEnemies: () -> Unit,
  onAskCoach: () -> Unit,
  onInputFocusChanged: (Boolean) -> Unit = {},
  draftReport: com.riftwise.app.domain.DraftAnalysisReport? = null,
) {
  val palette = LocalRiftPalette.current
  val lang = preferences.language

  var focusedEnemyId by remember(state.enemyMatchups) {
    mutableStateOf(state.enemyMatchups.firstOrNull()?.enemy?.id)
  }
  var showEnemyPicker by remember { mutableStateOf(false) }
  var enemySearch by remember { mutableStateOf("") }
  var inspectedItem by remember { mutableStateOf<ItemData?>(null) }
  var inspectedNote by remember { mutableStateOf("") }
  var inspectedRune by remember { mutableStateOf<RuneData?>(null) }
  var inspectedSpell by remember { mutableStateOf<SpellData?>(null) }

  val focusedMatchup =
    state.enemyMatchups.firstOrNull { it.enemy.id == focusedEnemyId }
      ?: state.highestThreat
      ?: state.enemyMatchups.firstOrNull()

  Column(
    modifier =
      Modifier.fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(12.dp)
        .testTag("overlay_counter_card"),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    // 1. Enemy Threat Strip + "+ศัตรู" Toggle
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Surface(
        onClick = { showEnemyPicker = !showEnemyPicker },
        shape = RoundedCornerShape(10.dp),
        color = palette.surfaceHigh,
        border = minimalSurfaceBorder(palette.primary),
        modifier = Modifier.testTag("overlay_counter_pick_enemy_button"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(3.dp),
        ) {
          Icon(
            Icons.Default.Add,
            contentDescription = null,
            tint = palette.primaryBright,
            modifier = Modifier.size(14.dp),
          )
          Text(
            text =
              if (state.selectedEnemies.isEmpty()) {
                if (lang == AppLanguage.TH) "ใส่ศัตรู" else "Enemies"
              } else {
                "${state.selectedEnemies.size}/5"
              },
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = palette.primaryBright,
          )
        }
      }

      if (state.enemyMatchups.isEmpty()) {
        Text(
          text =
            if (lang == AppLanguage.TH) "แตะ '+ใส่ศัตรู' หรือสแกนทีมตรงข้ามเพื่อปรับไอเทม"
            else "Tap '+Enemies' or scan opponents to adapt build",
          style = MaterialTheme.typography.labelSmall,
          color = palette.textSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f),
        )
      } else {
        LazyRow(
          modifier = Modifier.weight(1f),
          horizontalArrangement = Arrangement.spacedBy(5.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          items(state.enemyMatchups, key = { it.enemy.id }) { m ->
            val selected = m.enemy.id == focusedMatchup?.enemy?.id
            val borderTint =
              when (m.verdict) {
                LaneDifficulty.HARD -> ThreatCrimson
                LaneDifficulty.SKILL,
                LaneDifficulty.EVEN -> WarningAmber
                LaneDifficulty.EASY -> AdvantageEmerald
              }
            Box(
              modifier =
                Modifier.clip(CircleShape)
                  .border(
                    width = if (selected) 2.2.dp else 1.2.dp,
                    color = if (selected) palette.primaryBright else borderTint,
                    shape = CircleShape,
                  )
                  .clickable { focusedEnemyId = m.enemy.id }
                  .padding(1.5.dp)
                  .testTag("overlay_counter_enemy_${m.enemy.id}"),
            ) {
              ChampionCrestAvatar(champion = m.enemy, size = 28.dp)
            }
          }
        }
      }
    }

    // Inline Compact Enemy Picker & Team Presets (Zero Bottom Sheets)
    AnimatedVisibility(visible = showEnemyPicker) {
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = palette.surfaceHigh,
        border = minimalSurfaceBorder(),
        modifier = Modifier.fillMaxWidth().testTag("overlay_counter_inline_drawer"),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(10.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp),
          ) {
            OverlayQuickEnemyPreset.entries.forEach { preset ->
              Surface(
                onClick = {
                  onApplyPresetEnemies(preset.enemyIds)
                  showEnemyPicker = false
                },
                shape = RoundedCornerShape(8.dp),
                color = palette.surfaceHighest,
                border = minimalSurfaceBorder(palette.secondary),
                modifier = Modifier.testTag("overlay_counter_preset_${preset.name}"),
              ) {
                Text(
                  text = if (lang == AppLanguage.TH) preset.labelTh else preset.labelEn,
                  style = MaterialTheme.typography.labelSmall,
                  color = palette.secondary,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                )
              }
            }
            if (state.selectedEnemies.isNotEmpty()) {
              Surface(
                onClick = {
                  onClearEnemies()
                  showEnemyPicker = false
                },
                shape = RoundedCornerShape(8.dp),
                color = ThreatCrimson.copy(alpha = 0.14f),
                border = minimalSurfaceBorder(ThreatCrimson),
              ) {
                Text(
                  text = if (lang == AppLanguage.TH) "ล้าง" else "Clear",
                  style = MaterialTheme.typography.labelSmall,
                  color = ThreatCrimson,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                )
              }
            }
          }

          OutlinedTextField(
            value = enemySearch,
            onValueChange = { enemySearch = it },
            placeholder = {
              Text(
                text = if (lang == AppLanguage.TH) "เพิ่มศัตรูรายตัว..." else "Toggle enemy...",
                style = MaterialTheme.typography.labelSmall,
              )
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().onFocusChanged { onInputFocusChanged(it.isFocused) },
          )
          val filteredEnemies =
            remember(state.allChampions, state.selectedChampion, enemySearch) {
              val q = enemySearch.trim().lowercase()
              state.allChampions
                .filter { it.id != state.selectedChampion?.id }
                .filter { q.isBlank() || it.nameEn.lowercase().contains(q) || it.nameTh.lowercase().contains(q) }
                .take(10)
            }
          LazyRow(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            items(filteredEnemies, key = { "pick_${it.id}" }) { champ ->
              val picked = state.selectedEnemies.any { it.id == champ.id }
              Surface(
                onClick = { onToggleEnemy(champ.id) },
                shape = RoundedCornerShape(8.dp),
                color = if (picked) ThreatCrimson.copy(alpha = 0.2f) else palette.surface,
                border = minimalSurfaceBorder(if (picked) ThreatCrimson else null),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  ChampionCrestAvatar(champion = champ, size = 18.dp)
                  Text(
                    text = champ.displayName(lang),
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.textPrimary,
                    maxLines = 1,
                  )
                }
              }
            }
          }
        }
      }
    }

    // 2. 3-Line Counter Callout Card
    Surface(
      shape = RoundedCornerShape(14.dp),
      color = palette.surface,
      border = minimalSurfaceBorder(if (focusedMatchup != null) ThreatCrimson else null, width = 1.4.dp),
      modifier = Modifier.fillMaxWidth().testTag("overlay_counter_summary_card"),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(11.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        if (focusedMatchup != null) {
          val line1 =
            "${focusedMatchup.enemy.displayName(lang)} • ${if (lang == AppLanguage.TH) focusedMatchup.verdict.labelTh else focusedMatchup.verdict.labelEn} (${focusedMatchup.dangerAbilities(lang)})"
          val line2 = focusedMatchup.tacticalTip(lang)
          val line3 =
            if (lang == AppLanguage.TH) "จังหวะระวัง: ${focusedMatchup.keySpike(lang)}"
            else "Spike: ${focusedMatchup.keySpike(lang)}"
          Text(
            text = line1,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = WarningAmber,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = "$line2\n$line3",
            style = MaterialTheme.typography.bodySmall,
            color = palette.textPrimary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
        } else {
          val myChampName =
            state.selectedChampion?.displayName(lang) ?: (if (lang == AppLanguage.TH) "ตัวหลัก" else "Champion")
          val adaptLine =
            state.smartBuild?.buildDiff?.let {
              if (lang == AppLanguage.TH) it.adaptationHeadlineTh else it.adaptationHeadlineEn
            } ?: ""
          Text(
            text =
              if (lang == AppLanguage.TH) "บิลด์มาตรฐาน: $myChampName"
              else "Core Loadout: $myChampName",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = palette.primaryBright,
            maxLines = 1,
          )
          Text(
            text =
              adaptLine.ifBlank {
                if (lang == AppLanguage.TH) {
                  "ใส่รายชื่อศัตรูด้านบน หรือสแกนหน้าจอเพื่อให้ระบบสลับไอเทมแก้ทางให้อัตโนมัติ"
                } else {
                  "Pick enemies above or run Clean Scan to adapt counter items automatically."
                }
              },
            style = MaterialTheme.typography.bodySmall,
            color = palette.textSecondary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }

    // 3. 6-Slot Build Icon Row + Rune & Spell Badges + Inline 2-Line Tooltip
    val build = state.smartBuild
    if (build != null) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = palette.surfaceHigh,
        border = minimalSurfaceBorder(palette.primary),
        modifier = Modifier.fillMaxWidth().testTag("overlay_counter_build_strip"),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(11.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text =
                if (lang == AppLanguage.TH) "ไอเทมแนะนำ (แตะไอคอนดูเหตุผล)"
                else "Counter Build (Tap icon)",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = palette.primaryBright,
            )
            Surface(
              onClick = onAskCoach,
              shape = RoundedCornerShape(8.dp),
              color = palette.surfaceHighest,
              border = minimalSurfaceBorder(palette.secondary),
              modifier = Modifier.testTag("overlay_counter_ask_coach_button"),
            ) {
              Text(
                text = if (lang == AppLanguage.TH) "ถามโค้ช" else "Ask AI",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = palette.secondary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              )
            }
          }

          val entries =
            remember(build) {
              buildList {
                add(build.recommendedBoots)
                add(build.recommendedEnchant)
                addAll(build.prioritizedItems.take(4))
              }.distinctBy { it.item.id }
            }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.testTag("overlay_counter_build_row"),
          ) {
            items(entries, key = { it.item.id }) { entry ->
              ItemIconSlot(
                item = entry.item,
                size = 38.dp,
                accentColor =
                  when {
                    inspectedItem?.id == entry.item.id -> palette.primaryBright
                    entry.isAdapted -> palette.secondary
                    else -> palette.outline
                  },
                showCost = false,
                showName = false,
                language = lang,
                modifier = Modifier.testTag("overlay_build_item_${entry.item.id}"),
                onClick = {
                  inspectedRune = null
                  inspectedSpell = null
                  inspectedItem = entry.item
                  inspectedNote = entry.reason(lang)
                },
              )
            }
            build.keystone?.let { rune ->
              item(key = "rune_${rune.id}") {
                RuneIconSlot(
                  rune = rune,
                  size = 36.dp,
                  showLabel = false,
                  language = lang,
                  modifier = Modifier.testTag("overlay_build_rune_${rune.id}"),
                  onClick = {
                    inspectedItem = null
                    inspectedSpell = null
                    inspectedRune = rune
                    inspectedNote = rune.desc(lang)
                  },
                )
              }
            }
            items(build.spells.take(2), key = { "spell_${it.id}" }) { spell ->
              SpellIconSlot(
                spell = spell,
                size = 34.dp,
                showLabel = false,
                language = lang,
                modifier = Modifier.testTag("overlay_build_spell_${spell.id}"),
                onClick = {
                  inspectedItem = null
                  inspectedRune = null
                  inspectedSpell = spell
                  inspectedNote = spell.desc(lang)
                },
              )
            }
          }

          // Inline 2-Line Tooltip Banner (No modal window needed)
          val activeTitle =
            when {
              inspectedItem != null ->
                "${inspectedItem!!.displayName(lang)} • ${inspectedItem!!.cost}g"
              inspectedRune != null -> inspectedRune!!.displayName(lang)
              inspectedSpell != null ->
                listOfNotNull(
                  inspectedSpell!!.displayName(lang),
                  inspectedSpell!!.cooldownNote.takeIf { it.isNotBlank() },
                ).joinToString(" • ")
              else -> null
            }
          if (activeTitle != null) {
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = palette.surfaceHighest,
              border = minimalSurfaceBorder(palette.primary),
              modifier = Modifier.fillMaxWidth().testTag("overlay_counter_item_tooltip"),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = activeTitle,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = palette.primaryBright,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                  Text(
                    text = inspectedNote,
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.textPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
                IconButton(
                  onClick = {
                    inspectedItem = null
                    inspectedRune = null
                    inspectedSpell = null
                  },
                  modifier = Modifier.size(24.dp),
                ) {
                  Icon(
                    Icons.Default.Close,
                    contentDescription = "Close tooltip",
                    tint = palette.textMuted,
                    modifier = Modifier.size(14.dp),
                  )
                }
              }
            }
          }
        }
      }
    }

    // 4. Compact Counter Picks by Lane & Teamfight/Missing-Role Picks
    if (
      draftReport != null &&
        (draftReport.laneCounterPicks.isNotEmpty() || draftReport.teamNeedPicks.isNotEmpty())
    ) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = palette.surfaceHigh,
        border = minimalSurfaceBorder(SkillViolet),
        modifier = Modifier.fillMaxWidth().testTag("overlay_counter_picks_card"),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(11.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          if (draftReport.laneCounterPicks.isNotEmpty()) {
            Text(
              text =
                if (lang == AppLanguage.TH) "ตัวแก้ทางศัตรู (แยกตามเลน)"
                else "Lane Counters",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = ThreatCrimson,
            )
            draftReport.laneCounterPicks.forEach { group ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Text(
                  text =
                    when (group.lane) {
                      Lane.BARON -> if (lang == AppLanguage.TH) "บารอน" else "Baron"
                      Lane.JUNGLE -> if (lang == AppLanguage.TH) "ป่า" else "JG"
                      Lane.MID -> if (lang == AppLanguage.TH) "กลาง" else "Mid"
                      Lane.DRAGON -> if (lang == AppLanguage.TH) "มังกร" else "Duo"
                      Lane.SUPPORT -> if (lang == AppLanguage.TH) "ซัพ" else "Sup"
                    },
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = palette.primary,
                  modifier = Modifier.width(38.dp),
                )
                ChampionCrestAvatar(champion = group.targetEnemy, size = 18.dp)
                Text(
                  text = "➔",
                  style = MaterialTheme.typography.labelSmall,
                  color = palette.textMuted,
                )
                LazyRow(
                  modifier = Modifier.weight(1f),
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  items(group.counters, key = { "ov_cnt_${group.lane.name}_${it.champion.id}" }) { c ->
                    Surface(
                      shape = RoundedCornerShape(8.dp),
                      color = AdvantageEmerald.copy(alpha = 0.14f),
                      border = minimalSurfaceBorder(AdvantageEmerald.copy(alpha = 0.5f)),
                    ) {
                      Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                      ) {
                        ChampionCrestAvatar(champion = c.champion, size = 16.dp)
                        Text(
                          text = c.champion.displayName(lang),
                          style = MaterialTheme.typography.labelSmall,
                          color = palette.textPrimary,
                          maxLines = 1,
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          if (draftReport.teamNeedPicks.isNotEmpty()) {
            Text(
              text =
                if (lang == AppLanguage.TH) "ตัวทีมไฟต์ / เติมจุดที่ทีมขาด"
                else "Teamfight & Missing-Role Picks",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = SkillViolet,
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
              items(draftReport.teamNeedPicks, key = { "ov_need_${it.champion.id}" }) { pick ->
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = palette.surface,
                  border = minimalSurfaceBorder(SkillViolet.copy(alpha = 0.55f)),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                  ) {
                    ChampionCrestAvatar(champion = pick.champion, size = 20.dp)
                    Column {
                      Text(
                        text = pick.champion.displayName(lang),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = palette.textPrimary,
                      )
                      Text(
                        text = pick.reason(lang),
                        style = MaterialTheme.typography.labelSmall,
                        color = SkillViolet,
                        maxLines = 1,
                      )
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}
