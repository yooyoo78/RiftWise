package com.riftwise.app.ui.components

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.systemGestureExclusion
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlin.math.abs

/** Start of the band (below the top bar) excluded from the system back gesture. */
val DrawerEdgeExclusionTopOffset: Dp = 72.dp

/** Height of that band; Android honours at most 200dp of exclusions per edge. */
val DrawerEdgeExclusionHeight: Dp = 200.dp

/** Width of the start-edge strip that can open the navigation drawer with a swipe. */
val DrawerEdgeSwipeWidth: Dp = 24.dp

/**
 * Opens the navigation drawer when the user drags inward from the start screen edge.
 *
 * Only a gesture that *starts* inside the [edgeWidth] strip is considered, so horizontal pagers,
 * sliders and lazy rows elsewhere on the screen keep their own swipes. Events are observed in the
 * Initial pass without being consumed, so taps (e.g. the top-bar menu button) still go through;
 * they are consumed only once a clearly horizontal inward drag passes [openThreshold].
 */
fun Modifier.drawerEdgeSwipe(
  enabled: Boolean,
  edgeWidth: Dp = DrawerEdgeSwipeWidth,
  openThreshold: Dp = 24.dp,
  onOpen: () -> Unit,
): Modifier {
  if (!enabled) return this
  return this
    // On gesture-navigation devices the system back gesture owns the screen edges. Exclude a
    // limited band (Android caps exclusions at 200dp per edge) below the top bar so the drawer
    // edge swipe works there; the rest of the edge keeps the system back gesture.
    .composed {
      val density = LocalDensity.current
      val layoutDirection = LocalLayoutDirection.current
      Modifier.systemGestureExclusion { coords ->
        with(density) {
          val edgePx = edgeWidth.toPx()
          val top = DrawerEdgeExclusionTopOffset.toPx()
          val bottom =
            minOf(coords.size.height.toFloat(), top + DrawerEdgeExclusionHeight.toPx())
          if (bottom <= top) {
            Rect.Zero
          } else if (layoutDirection == LayoutDirection.Rtl) {
            val w = coords.size.width.toFloat()
            Rect(w - edgePx, top, w, bottom)
          } else {
            Rect(0f, top, edgePx, bottom)
          }
        }
      }
        .pointerInput(edgeWidth, openThreshold, layoutDirection) {
          val isRtl = layoutDirection == LayoutDirection.Rtl
          awaitEachGesture {
            val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
            val edgePx = edgeWidth.toPx()
            if (!isEdgeDown(down.position.x, size.width.toFloat(), edgePx, isRtl)) {
              return@awaitEachGesture
            }
            val thresholdPx = maxOf(openThreshold.toPx(), viewConfiguration.touchSlop)
            var total = Offset.Zero
            while (true) {
              val event = awaitPointerEvent(PointerEventPass.Initial)
              val change = event.changes.firstOrNull { it.id == down.id } ?: break
              if (!change.pressed) break
              total += change.positionChange()
              val inward = if (isRtl) -total.x else total.x
              if (abs(total.y) > viewConfiguration.touchSlop && abs(total.y) > abs(inward)) {
                break // vertical scroll: leave it to the content
              }
              if (inward < -viewConfiguration.touchSlop) break // dragging outward: not ours
              if (inward > thresholdPx && inward > abs(total.y) * 1.5f) {
                change.consume()
                onOpen()
                // Swallow the rest of this gesture so content underneath doesn't also react.
                while (true) {
                  val rest = awaitPointerEvent(PointerEventPass.Initial)
                  rest.changes.forEach { it.consume() }
                  if (rest.changes.none { it.pressed }) break
                }
                break
              }
            }
          }
        }
    }
}

/** True when a touch at [x] (px) falls inside the start-edge strip of a layout [width] px wide. */
fun isEdgeDown(x: Float, width: Float, edgePx: Float, isRtl: Boolean): Boolean =
  if (isRtl) x >= width - edgePx else x <= edgePx
