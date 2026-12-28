package com.riftwise.app.overlay

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.riftwise.app.ai.CoachSpeechState
import com.riftwise.app.data.ai.AiModelCatalog
import com.riftwise.app.data.local.UserPreferences
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.data.model.ChampionData
import com.riftwise.app.data.model.Lane
import com.riftwise.app.ui.components.ChampionCrestAvatar
import com.riftwise.app.ui.theme.AdvantageEmerald
import com.riftwise.app.ui.theme.LocalRiftPalette
import com.riftwise.app.ui.theme.ThreatCrimson
import com.riftwise.app.ui.theme.minimalSurfaceBorder
import com.riftwise.app.ui.viewmodel.CoachUiState
import com.riftwise.app.ui.viewmodel.GeminiUiState
import com.riftwise.app.ui.viewmodel.LiveCoachUiState

/**
 * Tab 2 (Bubble-Tailored): 3-Line Tactical Spotlight + Inline Champ/Lane Switcher + 1-Tap Prompt Chips.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OverlayCoachCard(
  state: CoachUiState,
  geminiState: GeminiUiState,
  latestAssistantReply: String?,
  speechState: CoachSpeechState,
  liveState: LiveCoachUiState,
  isQuickCaptureActive: Boolean,
  preferences: UserPreferences,
  onSelectChampion: (ChampionData) -> Unit,
  onSelectLane: (Lane) -> Unit,
  onAskGemini: (String) -> Unit,
  onToggleSpeak: (String, String) -> Unit,
  onStartLiveCountdownScan: () -> Unit,
  onInputFocusChanged: (Boolean) -> Unit = {},
  selectedCoachModelId: String = AiModelCatalog.AUTO_MODEL_ID,
  selectedLiveModelId: String = AiModelCatalog.AUTO_MODEL_ID,
  onSelectCoachModel: (String) -> Unit = {},
  onSelectLiveModel: (String) -> Unit = {},
  onClearLiveError: () -> Unit = {},
) {
  val palette = LocalRiftPalette.current
  val lang = preferences.language
  var subMode by remember { mutableIntStateOf(0) } // 0 = Guide, 1 = AI, 2 = Live
  var showInlinePicker by remember { mutableStateOf(false) }
  var champQuery by remember { mutableStateOf("") }
  var askDraft by remember { mutableStateOf("") }
  var expandFullText by remember { mutableStateOf(false) }

  val activeChamp = state.selectedChampion
  val primarySection = state.offlinePlaybook.firstOrNull()
  val secondSection = state.offlinePlaybook.getOrNull(1)

  val spotlightTitle: String
  val spotlightBody: String
  val accentColor: Color

  when (subMode) {
    1 -> {
      accentColor = palette.secondary
      spotlightTitle =
        when (geminiState) {
          is GeminiUiState.Loading ->
            if (lang == AppLanguage.TH) "กำลังวิเคราะห์คำถาม (${geminiState.modelLabel})..."
            else "Analyzing (${geminiState.modelLabel})..."
          is GeminiUiState.Streaming ->
            if (lang == AppLanguage.TH) "AI โค้ชกำลังตอบ..." else "Streaming Coach..."
          is GeminiUiState.Error ->
            if (lang == AppLanguage.TH) "เชื่อมต่อ AI ไม่สำเร็จ" else "AI Error"
          else ->
            if (lang == AppLanguage.TH) "สรุปแผน AI โค้ช (3 บรรทัด)" else "AI Coach 3-Line Call"
        }
      spotlightBody =
        when (geminiState) {
          is GeminiUiState.Streaming -> geminiState.text
          is GeminiUiState.Error -> geminiState.message
          else ->
            latestAssistantReply?.takeIf { it.isNotBlank() }
              ?: primarySection?.body(lang)
              ?: (if (lang == AppLanguage.TH) "แตะชิปด้านล่างเพื่อถามเทรดเลน ออกของ หรือทีมไฟต์"
              else "Tap a quick prompt below for laning, build, or fight plan.")
        }
    }
    2 -> {
      accentColor = AdvantageEmerald
      spotlightTitle =
        if (liveState.isAnalyzing) {
          if (lang == AppLanguage.TH) "กำลังอ่านภาพเกมสด..." else "Analyzing live screen..."
        } else {
          liveState.analysis?.headline?.takeIf { it.isNotBlank() }
            ?: if (lang == AppLanguage.TH) "Live Vision Coach (ไร้การบัง)" else "Live Vision Coach"
        }
      spotlightBody =
        liveState.errorMessage
          ?: liveState.analysis?.let { a ->
            listOfNotNull(
              a.earlyLanePlan.takeIf { it.isNotBlank() },
              a.recommendedItems.firstOrNull()?.takeIf { it.isNotBlank() }?.let {
                if (lang == AppLanguage.TH) "ไอเทมแนะนำ: $it" else "Next item: $it"
              },
              a.threatAlert.takeIf { it.isNotBlank() }?.let {
                if (lang == AppLanguage.TH) "ระวัง: $it" else "Watch: $it"
              },
            ).joinToString("\n")
          }
          ?: if (lang == AppLanguage.TH) {
            "กดสแกนสดเพื่อนับถอยหลังและซ่อน Bubble/แผง แล้วอ่านสถานการณ์หน้าจอให้อัตโนมัติ"
          } else {
            "Tap Live Scan to countdown & hide overlays cleanly, then receive a 3-line callout."
          }
    }
    else -> {
      accentColor = palette.primaryBright
      spotlightTitle =
        primarySection?.title(lang)
          ?: (activeChamp?.let { "${it.displayName(lang)} • ${if (lang == AppLanguage.TH) state.selectedLane.labelTh else state.selectedLane.labelEn}" }
          ?: if (lang == AppLanguage.TH) "แผนเล่น 3 บรรทัด" else "3-Line Playbook")
      val line1 = primarySection?.body(lang).orEmpty()
      val line2 = secondSection?.body(lang).orEmpty()
      val line3 =
        state.enemyContext.firstOrNull()?.let { enemy ->
          if (lang == AppLanguage.TH) "โฟกัสศัตรู: ระวัง ${enemy.displayName(lang)} ต้นเกมและเก็บสกิลหนี"
          else "Target focus: respect ${enemy.displayName(lang)} spike and hold disengage"
        }.orEmpty()
      spotlightBody =
        listOf(line1, line2, line3)
          .filter { it.isNotBlank() }
          .joinToString("\n")
          .ifBlank {
            if (lang == AppLanguage.TH) "เลือกแชมเปี้ยนด้านบนเพื่อดูแผนเล่น 3 บรรทัด"
            else "Select a champion above for a 3-line tactical summary."
          }
    }
  }

  Column(
    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp).testTag("overlay_coach_card"),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    // 1. Compact Header Strip: Champ•Lane Selector + Mode Pill + TTS Button
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Surface(
        onClick = { showInlinePicker = !showInlinePicker },
        shape = RoundedCornerShape(10.dp),
        color = palette.surface,
        border = minimalSurfaceBorder(),
        modifier = Modifier.weight(1f).testTag("overlay_coach_champ_chip"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 6.dp, vertical = 5.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
          if (activeChamp != null) {
            ChampionCrestAvatar(champion = activeChamp, size = 20.dp)
          }
          Text(
            text =
              "${activeChamp?.displayName(lang) ?: "Champ"} • ${if (lang == AppLanguage.TH) state.selectedLane.labelTh else state.selectedLane.labelEn}",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = palette.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
          )
          Icon(
            imageVector = Icons.Default.KeyboardArrowDown,
            contentDescription = "Switch champion",
            tint = palette.textSecondary,
            modifier = Modifier.size(15.dp),
          )
        }
      }

      Surface(
        shape = RoundedCornerShape(10.dp),
        color = palette.surfaceHigh,
        border = minimalSurfaceBorder(),
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          CoachMiniModeChip(
            label = if (lang == AppLanguage.TH) "แผน" else "Tip",
            selected = subMode == 0,
            accent = palette.primaryBright,
            onClick = { subMode = 0 },
            tag = "overlay_coach_mode_guide",
          )
          CoachMiniModeChip(
            label = "AI",
            selected = subMode == 1,
            accent = palette.secondary,
            onClick = { subMode = 1 },
            tag = "overlay_coach_mode_ai",
          )
          CoachMiniModeChip(
            label = if (lang == AppLanguage.TH) "สด" else "Live",
            selected = subMode == 2,
            accent = AdvantageEmerald,
            onClick = { subMode = 2 },
            tag = "overlay_coach_mode_live",
          )
        }
      }

      val isSpeakingThis =
        speechState.isSpeaking && speechState.activeMessageId == "overlay_spotlight"
      Surface(
        onClick = { onToggleSpeak("overlay_spotlight", spotlightBody) },
        shape = CircleShape,
        color = if (isSpeakingThis) palette.primary.copy(alpha = 0.2f) else palette.surfaceHigh,
        border = minimalSurfaceBorder(if (isSpeakingThis) palette.primaryBright else null),
        modifier = Modifier.size(32.dp).testTag("overlay_coach_speak_button"),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector =
              if (isSpeakingThis) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = if (lang == AppLanguage.TH) "อ่านออกเสียง" else "Speak advice",
            tint = if (isSpeakingThis) palette.primaryBright else palette.secondary,
            modifier = Modifier.size(16.dp),
          )
        }
      }
    }

    // 1.5 Quick 1-Tap Lane Selector Strip
    LazyRow(
      modifier = Modifier.fillMaxWidth().testTag("overlay_coach_quick_lane_strip"),
      horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
      items(Lane.entries, key = { it.name }) { lane ->
        val sel = lane == state.selectedLane
        val shortLabel =
          when (lane) {
            Lane.BARON -> if (lang == AppLanguage.TH) "บารอน" else "Baron"
            Lane.JUNGLE -> if (lang == AppLanguage.TH) "ป่า" else "JG"
            Lane.MID -> if (lang == AppLanguage.TH) "กลาง" else "Mid"
            Lane.DRAGON -> if (lang == AppLanguage.TH) "มังกร" else "Duo"
            Lane.SUPPORT -> if (lang == AppLanguage.TH) "ซัพ" else "Sup"
          }
        Surface(
          onClick = { onSelectLane(lane) },
          shape = RoundedCornerShape(8.dp),
          color = if (sel) palette.primary.copy(alpha = 0.22f) else palette.surface,
          border = minimalSurfaceBorder(if (sel) palette.primaryBright else null),
          modifier = Modifier.testTag("overlay_coach_quick_lane_${lane.name}"),
        ) {
          Text(
            text = shortLabel,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (sel) FontWeight.Bold else FontWeight.Medium,
            color = if (sel) palette.primaryBright else palette.textSecondary,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
          )
        }
      }
    }

    // Optional Inline Champion & Lane Selector Drawer (Zero Modal Windows)
    AnimatedVisibility(visible = showInlinePicker) {
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = palette.surfaceHigh,
        border = minimalSurfaceBorder(palette.primary),
        modifier = Modifier.fillMaxWidth().testTag("overlay_coach_inline_picker"),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(10.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          LazyRow(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            items(Lane.entries, key = { it.name }) { lane ->
              val sel = lane == state.selectedLane
              FilterChip(
                selected = sel,
                onClick = { onSelectLane(lane) },
                label = {
                  Text(
                    text = if (lang == AppLanguage.TH) lane.labelTh else lane.labelEn,
                    style = MaterialTheme.typography.labelSmall,
                  )
                },
                modifier = Modifier.testTag("overlay_coach_lane_${lane.name}"),
              )
            }
          }
          OutlinedTextField(
            value = champQuery,
            onValueChange = { champQuery = it },
            placeholder = {
              Text(
                text = if (lang == AppLanguage.TH) "ค้นหาแชมเปี้ยน..." else "Find champion...",
                style = MaterialTheme.typography.labelSmall,
              )
            },
            leadingIcon = {
              Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.size(15.dp))
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().onFocusChanged { onInputFocusChanged(it.isFocused) },
          )
          val filtered =
            remember(state.allChampions, champQuery, state.selectedLane, state.recentChampionIds) {
              val q = champQuery.trim().lowercase()
              val recentIdx = state.recentChampionIds.withIndex().associate { (idx, id) -> id to idx }
              state.allChampions
                .filter { c ->
                  q.isBlank() || c.nameEn.lowercase().contains(q) || c.nameTh.lowercase().contains(q)
                }
                .sortedWith(
                  compareBy<ChampionData>(
                    { recentIdx[it.id] ?: Int.MAX_VALUE },
                    { if (state.selectedLane in it.lanes) 0 else 1 },
                    { it.nameEn },
                  )
                )
                .take(16)
            }
          LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(filtered, key = { it.id }) { champ ->
              Surface(
                onClick = {
                  onSelectChampion(champ)
                  showInlinePicker = false
                },
                shape = RoundedCornerShape(8.dp),
                color =
                  if (champ.id == activeChamp?.id) palette.surfaceHighest
                  else palette.surface,
                border =
                  minimalSurfaceBorder(
                    if (champ.id == activeChamp?.id) palette.primaryBright else null,
                  ),
                modifier = Modifier.testTag("overlay_coach_pick_champ_${champ.id}"),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  ChampionCrestAvatar(champion = champ, size = 20.dp)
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

    // 2. 3-Line Tactical Spotlight Card (Respects Theme, Font & High-Contrast Settings)
    Surface(
      onClick = { expandFullText = !expandFullText },
      shape = RoundedCornerShape(14.dp),
      color = palette.surface,
      border = minimalSurfaceBorder(accentColor, width = 1.4.dp),
      modifier = Modifier.fillMaxWidth().testTag("overlay_coach_spotlight_card"),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text = spotlightTitle,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = accentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
          )
          if (subMode == 1 || subMode == 2) {
            val isLive = subMode == 2
            val activeModelId = if (isLive) selectedLiveModelId else selectedCoachModelId
            val activeSpec = remember(activeModelId) { AiModelCatalog.findById(activeModelId) }
            Surface(
              onClick = {
                val candidates =
                  if (isLive) {
                    listOf(AiModelCatalog.AUTO_MODEL_ID) +
                      state.availableModels.filter { it.supportsVision }.map { it.id }
                  } else {
                    listOf(AiModelCatalog.AUTO_MODEL_ID) + state.availableModels.map { it.id }
                  }.distinct()
                val currentIdx = candidates.indexOf(activeModelId)
                val nextIdx = if (currentIdx >= 0) (currentIdx + 1) % candidates.size else 0
                val nextModelId = candidates[nextIdx]
                if (isLive) onSelectLiveModel(nextModelId) else onSelectCoachModel(nextModelId)
              },
              shape = RoundedCornerShape(6.dp),
              color = palette.surfaceHigh,
              border = minimalSurfaceBorder(accentColor),
              modifier = Modifier.testTag("overlay_model_switcher_chip"),
            ) {
              Text(
                text = activeSpec.displayName.take(13),
                style = MaterialTheme.typography.labelSmall,
                color = accentColor,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
              )
            }
          }
          if (state.enemyContext.isNotEmpty()) {
            Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
              state.enemyContext.take(3).forEach { enemy ->
                Box(modifier = Modifier.border(1.dp, ThreatCrimson, CircleShape)) {
                  ChampionCrestAvatar(champion = enemy, size = 18.dp)
                }
              }
            }
          }
        }

        val bodyStyle = MaterialTheme.typography.bodySmall
        Text(
          text = spotlightBody,
          style = bodyStyle.copy(lineHeight = bodyStyle.fontSize * 1.42f),
          color = palette.textPrimary,
          maxLines = if (expandFullText) 12 else 3,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.testTag("overlay_coach_spotlight_text"),
        )
      }
    }

    // Live Vision Scan Error Recovery Card
    if (subMode == 2 && liveState.errorMessage != null) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = ThreatCrimson.copy(alpha = 0.14f),
        border = minimalSurfaceBorder(ThreatCrimson),
        modifier = Modifier.fillMaxWidth().testTag("overlay_live_error_card"),
      ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = liveState.errorMessage.orEmpty(),
            style = MaterialTheme.typography.bodySmall,
            color = ThreatCrimson,
          )
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Surface(
              onClick = {
                onClearLiveError()
                onStartLiveCountdownScan()
              },
              shape = RoundedCornerShape(8.dp),
              color = AdvantageEmerald,
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = if (lang == AppLanguage.TH) "ลองสแกนใหม่" else "Retry Scan",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF03170D),
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.padding(vertical = 6.dp),
              )
            }
            Surface(
              onClick = {
                onSelectLiveModel(AiModelCatalog.AUTO_MODEL_ID)
                onClearLiveError()
              },
              shape = RoundedCornerShape(8.dp),
              color = palette.surfaceHigh,
              border = minimalSurfaceBorder(palette.secondary),
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = if (lang == AppLanguage.TH) "สลับเป็น Auto" else "Use Auto",
                style = MaterialTheme.typography.labelSmall,
                color = palette.secondary,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.padding(vertical = 6.dp),
              )
            }
          }
        }
      }
    }

    // 3. Mode-Specific Quick Controls (1-Tap Prompts / Compact Input / Live Countdown Scan)
    if (subMode == 2) {
      Button(
        onClick = onStartLiveCountdownScan,
        enabled = isQuickCaptureActive && !liveState.isAnalyzing,
        colors =
          ButtonDefaults.buttonColors(
            containerColor = AdvantageEmerald,
            contentColor = Color(0xFF03170D),
          ),
        modifier =
          Modifier.fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag("overlay_coach_live_scan_button"),
      ) {
        Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text =
            if (!isQuickCaptureActive) {
              if (lang == AppLanguage.TH) "เปิดสิทธิ์จับภาพในแท็บ 'สแกน' ก่อน" else "Enable Capture in Scan Tab"
            } else if (lang == AppLanguage.TH) {
              "สแกนสด ${preferences.overlayCountdownSeconds.coerceAtLeast(1)} วิ (ซ่อนอัตโนมัติ)"
            } else {
              "Live Clean Scan (${preferences.overlayCountdownSeconds.coerceAtLeast(1)}s)"
            },
          style = MaterialTheme.typography.labelMedium,
          fontWeight = FontWeight.Bold,
        )
      }
    } else {
      LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        itemsIndexed(state.quickPrompts.take(5), key = { _, p -> p.id }) { idx, prompt ->
          Surface(
            onClick = {
              subMode = 1
              onAskGemini(prompt.fullQuestion)
            },
            shape = RoundedCornerShape(999.dp),
            color = palette.surfaceHigh,
            border = minimalSurfaceBorder(palette.secondary),
            modifier = Modifier.testTag("overlay_coach_prompt_$idx"),
          ) {
            Text(
              text = prompt.shortLabel,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.SemiBold,
              color = palette.secondary,
              maxLines = 1,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
          }
        }
      }

      if (subMode == 1) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
          OutlinedTextField(
            value = askDraft,
            onValueChange = { askDraft = it },
            placeholder = {
              Text(
                text = if (lang == AppLanguage.TH) "ถามโค้ชสั้นๆ..." else "Quick ask...",
                style = MaterialTheme.typography.labelSmall,
              )
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions =
              KeyboardActions(
                onSend = {
                  val q = askDraft.trim()
                  if (q.isNotEmpty()) {
                    onAskGemini(q)
                    askDraft = ""
                  }
                }
              ),
            modifier =
              Modifier.weight(1f)
                .testTag("overlay_coach_quick_input")
                .onFocusChanged { onInputFocusChanged(it.isFocused) },
          )
          IconButton(
            onClick = {
              val q = askDraft.trim()
              if (q.isNotEmpty()) {
                onAskGemini(q)
                askDraft = ""
              }
            },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("overlay_coach_send_button"),
          ) {
            Icon(
              Icons.AutoMirrored.Filled.Send,
              contentDescription = "Send",
              tint = palette.secondary,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun CoachMiniModeChip(
  label: String,
  selected: Boolean,
  accent: Color,
  onClick: () -> Unit,
  tag: String,
) {
  val palette = LocalRiftPalette.current
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(7.dp),
    color = if (selected) accent.copy(alpha = 0.22f) else Color.Transparent,
    modifier = Modifier.padding(2.dp).testTag(tag),
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
      color = if (selected) accent else palette.textSecondary,
      modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp),
    )
  }
}
