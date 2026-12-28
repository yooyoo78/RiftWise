package com.riftwise.app.capture

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import com.riftwise.app.ai.ScreenChampionScanner
import com.riftwise.app.ai.ScreenScanOutcome
import com.riftwise.app.data.local.PreferencesRepository
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.data.model.ChampionData
import com.riftwise.app.data.model.Lane
import com.riftwise.app.data.repository.GameDataRepository
import com.riftwise.app.domain.ChampionScanMatchResult
import com.riftwise.app.domain.ScanLaneAssignment
import com.riftwise.app.domain.ScanLaneCandidate
import com.riftwise.app.domain.ScanLaneResolver
import kotlin.math.max
import kotlin.math.roundToInt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class CaptureTarget {
  QUICK_SCAN_SHEET,
  LIVE_COACH,
}

data class QuickScanUiState(
  val isSheetOpen: Boolean = false,
  val isQuickCaptureActive: Boolean = false,
  val isScanning: Boolean = false,
  val countdownSeconds: Int? = null,
  val previewBitmap: Bitmap? = null,
  val sourceUri: Uri? = null,
  val scanResult: ChampionScanMatchResult? = null,
  val errorMessage: String? = null,
  val autoAppliedToAllModes: Boolean = false,
  val lastCaptureSummary: String? = null,
  /** Lane the user picked before capturing (persisted as the last-used scan lane). */
  val preCaptureLane: Lane? = null,
  /** Editable lanes for the scanned roster, shown on the confirm screen. */
  val laneAssignment: ScanLaneAssignment? = null,
  /** True while a scan result waits for the user's Confirm before it is sent anywhere. */
  val awaitingConfirmation: Boolean = false,
)

class QuickScanCoordinator(
  private val context: Context,
  private val repository: GameDataRepository,
  private val preferencesRepository: PreferencesRepository,
  private val scanner: ScreenChampionScanner,
  private val onApplyDetectedRoster:
    (myChampionId: String?, lane: Lane, allyIds: List<String>, enemyIds: List<String>) -> Unit,
) {
  private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
  private var scanJob: Job? = null
  private var countdownJob: Job? = null

  private val _uiState = MutableStateFlow(QuickScanUiState())
  val uiState: StateFlow<QuickScanUiState> = _uiState.asStateFlow()

  private val _captureTarget = MutableStateFlow(CaptureTarget.QUICK_SCAN_SHEET)
  val captureTarget: StateFlow<CaptureTarget> = _captureTarget.asStateFlow()

  private val _liveCoachFrames = MutableSharedFlow<Bitmap>(extraBufferCapacity = 2)
  val liveCoachFrames: SharedFlow<Bitmap> = _liveCoachFrames.asSharedFlow()

  private val _openLiveCoachRequested = MutableStateFlow(false)
  val openLiveCoachRequested: StateFlow<Boolean> = _openLiveCoachRequested.asStateFlow()

  @Volatile var lastPostGameBitmap: Bitmap? = null
    private set

  init {
    scope.launch {
      runCatching { preferencesRepository.preferencesFlow.first() }
        .getOrNull()
        ?.lastScanLaneId
        ?.let { id -> Lane.entries.firstOrNull { it.name == id } }
        ?.let { saved -> _uiState.update { if (it.preCaptureLane == null) it.copy(preCaptureLane = saved) else it } }
    }
  }

  /** Picks the user's lane before capture; it always overrides the AI lane guess for "me". */
  fun selectPreCaptureLane(lane: Lane) {
    _uiState.update { it.copy(preCaptureLane = lane) }
    scope.launch { runCatching { preferencesRepository.setLastScanLane(lane) } }
  }

  fun setCaptureTarget(target: CaptureTarget) {
    _captureTarget.value = target
  }

  fun dispatchLiveCoachFrame(bitmap: Bitmap) {
    _liveCoachFrames.tryEmit(bitmap)
  }

  fun requestOpenLiveCoach() {
    _captureTarget.value = CaptureTarget.LIVE_COACH
    _openLiveCoachRequested.value = true
  }

  fun consumeOpenLiveCoachRequest() {
    _openLiveCoachRequested.value = false
  }

  private val _openAnalyzerRequested = MutableStateFlow(false)
  val openAnalyzerRequested: StateFlow<Boolean> = _openAnalyzerRequested.asStateFlow()

  /** Asks the full app (main window or overlay full-app window) to open the 1v5 Analyzer. */
  fun requestOpenAnalyzer() {
    _openAnalyzerRequested.value = true
  }

  fun consumeOpenAnalyzerRequest() {
    _openAnalyzerRequested.value = false
  }

  fun openSheet() {
    _captureTarget.value = CaptureTarget.QUICK_SCAN_SHEET
    _uiState.update { it.copy(isSheetOpen = true) }
  }

  fun dismissSheet() {
    _uiState.update { it.copy(isSheetOpen = false) }
  }

  fun setQuickCaptureActive(active: Boolean) {
    _uiState.update { it.copy(isQuickCaptureActive = active) }
  }

  fun clearError() {
    _uiState.update { it.copy(errorMessage = null) }
  }

  fun scanUriAsync(uri: Uri, openSheet: Boolean = true) {
    scanJob?.cancel()
    scanJob =
      scope.launch {
        val preview = withContext(Dispatchers.IO) { decodePreviewThumbnail(uri) }
        lastPostGameBitmap = null
        _uiState.update {
          it.copy(
            isSheetOpen = openSheet || it.isSheetOpen,
            isScanning = true,
            previewBitmap = preview ?: it.previewBitmap,
            sourceUri = uri,
            errorMessage = null,
            autoAppliedToAllModes = false,
          )
        }
        repository.ensureSeeded()
        val catalog = repository.champions.first()
        val prefs = preferencesRepository.preferencesFlow.first()
        val lang = prefs.language
        val modelId = prefs.selectedLiveModelId
        val outcome = scanner.scanUri(uri, catalog, lang, modelId)
        handleOutcome(outcome, lang)
      }
  }

  suspend fun scanCapturedBitmap(
    bitmap: Bitmap,
    openSheet: Boolean = true,
  ): ScreenScanOutcome {
    val thumb = withContext(Dispatchers.Default) { createThumbnail(bitmap, 640) }
    val sharpCopy = withContext(Dispatchers.Default) { createThumbnail(bitmap, 1440) }
    lastPostGameBitmap = sharpCopy
    _uiState.update {
      it.copy(
        isSheetOpen = openSheet || it.isSheetOpen,
        isScanning = true,
        countdownSeconds = null,
        previewBitmap = thumb,
        sourceUri = null,
        errorMessage = null,
        autoAppliedToAllModes = false,
      )
    }
    repository.ensureSeeded()
    val catalog = repository.champions.first()
    val prefs = preferencesRepository.preferencesFlow.first()
    val lang = prefs.language
    val modelId = prefs.selectedLiveModelId
    val outcome = scanner.scanBitmap(bitmap, catalog, lang, modelId)
    handleOutcome(outcome, lang)
    return outcome
  }

  fun startCountdownAndCapture(seconds: Int = 3, onFireCapture: () -> Unit) {
    countdownJob?.cancel()
    countdownJob =
      scope.launch {
        for (sec in seconds downTo 1) {
          _uiState.update { it.copy(countdownSeconds = sec, errorMessage = null) }
          delay(1000L)
        }
        _uiState.update { it.copy(countdownSeconds = null) }
        onFireCapture()
      }
  }

  fun cancelCountdown() {
    countdownJob?.cancel()
    _uiState.update { it.copy(countdownSeconds = null) }
  }

  fun setDetectedMyChampion(champion: ChampionData) {
    val current = _uiState.value.scanResult ?: return
    val updatedAllies =
      if (champion.id in current.allies.map { it.id }) {
        current.allies
      } else {
        (listOf(champion) + current.allies).distinctBy { it.id }.take(5)
      }
    val updatedEnemies = current.enemies.filter { it.id != champion.id }
    val updated =
      current.copy(
        myChampion = champion,
        allies = updatedAllies,
        enemies = updatedEnemies,
      )
    stageOrApply(updated)
  }

  /** User override of their own lane on the confirm screen. */
  fun setDetectedLane(lane: Lane) {
    val current = _uiState.value.scanResult ?: return
    val assignment = _uiState.value.laneAssignment
    val updatedAssignment =
      if (assignment != null) ScanLaneResolver.overrideMyLane(assignment, lane)
      else buildAssignment(current, userLane = lane)
    _uiState.update {
      it.copy(
        scanResult = current.copy(detectedLane = lane),
        laneAssignment = updatedAssignment,
        preCaptureLane = lane,
      )
    }
    scope.launch { runCatching { preferencesRepository.setLastScanLane(lane) } }
    if (!_uiState.value.awaitingConfirmation) applyAndStore(_uiState.value.scanResult ?: return)
  }

  fun setAllyLane(championId: String, lane: Lane?) {
    val assignment = _uiState.value.laneAssignment ?: return
    _uiState.update { it.copy(laneAssignment = ScanLaneResolver.reassignAlly(assignment, championId, lane)) }
  }

  fun setEnemyLane(championId: String, lane: Lane?) {
    val assignment = _uiState.value.laneAssignment ?: return
    _uiState.update { it.copy(laneAssignment = ScanLaneResolver.reassignEnemy(assignment, championId, lane)) }
  }

  /**
   * Sends the confirmed roster to 1v5 / Draft / AI Coach. The user's lane (confirm screen or
   * pre-capture pick) is what gets sent for "me". Returns false when nothing could be sent.
   */
  fun confirmDetectedRoster(): Boolean {
    val state = _uiState.value
    val result = state.scanResult ?: return false
    val assignment = state.laneAssignment ?: buildAssignment(result, userLane = state.preCaptureLane)
    val myLane = assignment.myLane ?: return false
    val confirmed = result.copy(detectedLane = myLane)
    _uiState.update { it.copy(laneAssignment = assignment, awaitingConfirmation = false) }
    applyAndStore(confirmed)
    return true
  }

  /** Drops a scan that has not been confirmed yet (nothing was sent). */
  fun discardPendingScan() {
    _uiState.update {
      it.copy(
        awaitingConfirmation = false,
        scanResult = null,
        laneAssignment = null,
        autoAppliedToAllModes = false,
        lastCaptureSummary = null,
      )
    }
  }

  fun removeDetectedAlly(champId: String) {
    val current = _uiState.value.scanResult ?: return
    val updatedAllies = current.allies.filterNot { it.id == champId }
    val updatedMyChamp =
      if (current.myChampion?.id == champId) updatedAllies.firstOrNull() else current.myChampion
    stageOrApply(
      current.copy(
        allies = updatedAllies,
        myChampion = updatedMyChamp,
        skippedUnpickedCount = current.skippedUnpickedCount + 1,
      )
    )
  }

  fun removeDetectedEnemy(champId: String) {
    val current = _uiState.value.scanResult ?: return
    val updatedEnemies = current.enemies.filterNot { it.id == champId }
    stageOrApply(
      current.copy(
        enemies = updatedEnemies,
        skippedUnpickedCount = current.skippedUnpickedCount + 1,
      )
    )
  }

  fun reportCaptureError(message: String) {
    _uiState.update {
      it.copy(
        isScanning = false,
        countdownSeconds = null,
        errorMessage = message,
      )
    }
  }

  @Volatile private var lastLanguage: AppLanguage = AppLanguage.TH

  private fun handleOutcome(outcome: ScreenScanOutcome, language: AppLanguage) {
    lastLanguage = language
    when (outcome) {
      is ScreenScanOutcome.Success -> {
        val res = outcome.result
        if (res.allies.isEmpty() && res.enemies.isEmpty()) {
          _uiState.update {
            it.copy(
              isScanning = false,
              scanResult = res,
              autoAppliedToAllModes = false,
              errorMessage =
                if (language == AppLanguage.TH) {
                  "ยังไม่พบแชมเปี้ยนที่เลือกแล้วในภาพนี้ (ข้ามช่องที่ยังไม่เลือก ${res.skippedUnpickedCount} ช่อง) ลองแคปใหม่เมื่อมีคนเลือกตัวแล้ว"
                } else {
                  "No locked/picked champions detected yet (skipped ${res.skippedUnpickedCount} empty slots). Capture again once champions are picked."
                },
            )
          }
        } else {
          stageForConfirmation(res, language)
        }
      }
      is ScreenScanOutcome.Failure -> {
        _uiState.update {
          it.copy(
            isScanning = false,
            autoAppliedToAllModes = false,
            errorMessage = outcome.message,
          )
        }
      }
    }
  }

  private fun buildAssignment(result: ChampionScanMatchResult, userLane: Lane?): ScanLaneAssignment =
    ScanLaneResolver.resolve(
      myChampion = result.myChampion?.let { ScanLaneCandidate(it.id, it.lanes) },
      userLane = userLane,
      aiLane = result.aiDetectedLane,
      allies = result.allies.map { ScanLaneCandidate(it.id, it.lanes) },
      enemies = result.enemies.map { ScanLaneCandidate(it.id, it.lanes) },
    )

  /** Holds a fresh scan on the confirm screen; nothing is sent until [confirmDetectedRoster]. */
  private fun stageForConfirmation(result: ChampionScanMatchResult, language: AppLanguage) {
    val assignment = buildAssignment(result, userLane = _uiState.value.preCaptureLane)
    val staged = assignment.myLane?.let { result.copy(detectedLane = it) } ?: result
    _uiState.update {
      it.copy(
        isScanning = false,
        scanResult = staged,
        laneAssignment = assignment,
        awaitingConfirmation = true,
        errorMessage = null,
        autoAppliedToAllModes = false,
        lastCaptureSummary = rosterSummary(staged, language),
      )
    }
  }

  /** Roster edits stay on the confirm screen while pending; after Confirm they apply directly. */
  private fun stageOrApply(updated: ChampionScanMatchResult) {
    val state = _uiState.value
    if (state.awaitingConfirmation) {
      val userLane = state.laneAssignment?.myLane ?: state.preCaptureLane
      val assignment = buildAssignment(updated, userLane = userLane)
      _uiState.update { it.copy(scanResult = updated, laneAssignment = assignment) }
    } else {
      applyAndStore(updated)
    }
  }

  private fun rosterSummary(result: ChampionScanMatchResult, language: AppLanguage): String =
    if (language == AppLanguage.TH) {
      "ฝั่งเรา ${result.allies.size} • ฝั่งตรงข้าม ${result.enemies.size}" +
        if (result.skippedUnpickedCount > 0) " (ข้ามช่องว่าง ${result.skippedUnpickedCount})" else ""
    } else {
      "Allies ${result.allies.size} • Enemies ${result.enemies.size}" +
        if (result.skippedUnpickedCount > 0) " (skipped ${result.skippedUnpickedCount} empty)" else ""
    }

  private fun applyAndStore(
    result: ChampionScanMatchResult,
    language: AppLanguage = lastLanguage,
  ) {
    val allyIds = result.allies.map { it.id }
    val enemyIds = result.enemies.map { it.id }
    onApplyDetectedRoster(
      result.myChampion?.id,
      result.detectedLane,
      allyIds,
      enemyIds,
    )
    val summary = rosterSummary(result, language)
    _uiState.update {
      it.copy(
        isScanning = false,
        scanResult = result,
        errorMessage = null,
        autoAppliedToAllModes = true,
        lastCaptureSummary = summary,
      )
    }
  }

  private fun decodePreviewThumbnail(uri: Uri): Bitmap? {
    return try {
      val opts = BitmapFactory.Options().apply { inSampleSize = 2 }
      context.contentResolver.openInputStream(uri)?.use { stream ->
        BitmapFactory.decodeStream(stream, null, opts)
      }?.let { createThumbnail(it, 640) }
    } catch (_: Exception) {
      null
    }
  }

  private fun createThumbnail(source: Bitmap, maxDim: Int = 640): Bitmap {
    val maxSide = max(source.width, source.height)
    if (maxSide <= maxDim || maxSide <= 0) return source
    val ratio = maxDim.toFloat() / maxSide.toFloat()
    val w = (source.width * ratio).roundToInt().coerceAtLeast(1)
    val h = (source.height * ratio).roundToInt().coerceAtLeast(1)
    return Bitmap.createScaledBitmap(source, w, h, true)
  }
}
