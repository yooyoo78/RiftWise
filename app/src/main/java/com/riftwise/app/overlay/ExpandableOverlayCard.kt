package com.riftwise.app.overlay

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.riftwise.app.data.model.AppLanguage
import com.riftwise.app.ui.theme.LocalRiftPalette
import com.riftwise.app.ui.theme.minimalSurfaceBorder

/** Bilingual helper used by the compact overlay cards. */
internal fun overlayText(lang: AppLanguage, th: String, en: String): String =
  if (lang == AppLanguage.TH) th else en

/**
 * Shared compact overlay card: a one-line title plus a short summary (ellipsized to
 * [collapsedMaxLines]) and a "ดูเพิ่ม / See more" affordance. Tapping the card expands it in
 * place to show the full summary and optional [expandedContent]; tapping again collapses it.
 *
 * The card never uses a fixed height, so it is always safe inside a vertically scrolling tab.
 */
@Composable
fun ExpandableOverlayCard(
  title: String,
  summary: String,
  language: AppLanguage,
  modifier: Modifier = Modifier,
  accent: Color? = null,
  borderColor: Color? = accent,
  borderWidth: Dp = 1.dp,
  containerColor: Color? = null,
  collapsedMaxLines: Int = 2,
  initiallyExpanded: Boolean = false,
  tag: String? = null,
  stateKey: Any? = null,
  summaryTag: String? = null,
  leading: (@Composable RowScope.() -> Unit)? = null,
  trailing: (@Composable RowScope.() -> Unit)? = null,
  alwaysVisibleContent: (@Composable ColumnScope.() -> Unit)? = null,
  expandedContent: (@Composable ColumnScope.() -> Unit)? = null,
) {
  val palette = LocalRiftPalette.current
  val titleColor = accent ?: palette.primaryBright
  var expanded by rememberSaveable(stateKey ?: tag ?: title) { mutableStateOf(initiallyExpanded) }
  var summaryOverflows by remember(summary) { mutableStateOf(false) }
  val canExpand = expanded || summaryOverflows || expandedContent != null

  Surface(
    onClick = { if (canExpand) expanded = !expanded },
    shape = RoundedCornerShape(14.dp),
    color = containerColor ?: palette.surface,
    border = minimalSurfaceBorder(borderColor, width = borderWidth),
    modifier =
      modifier
        .fillMaxWidth()
        .animateContentSize()
        .then(if (tag != null) Modifier.testTag(tag) else Modifier),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 11.dp, vertical = 9.dp),
      verticalArrangement = Arrangement.spacedBy(5.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        leading?.invoke(this)
        Text(
          text = title,
          style = MaterialTheme.typography.labelLarge,
          fontWeight = FontWeight.Bold,
          color = titleColor,
          maxLines = if (expanded) 3 else 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f),
        )
        trailing?.invoke(this)
        if (canExpand) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = if (tag != null) Modifier.testTag("${tag}_more") else Modifier,
          ) {
            Text(
              text =
                if (expanded) overlayText(language, "ย่อ", "Less")
                else overlayText(language, "ดูเพิ่ม", "See more"),
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.SemiBold,
              color = palette.secondary,
              maxLines = 1,
            )
            Icon(
              imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
              contentDescription = null,
              tint = palette.secondary,
              modifier = Modifier.size(14.dp),
            )
          }
        }
      }

      if (summary.isNotBlank()) {
        val bodyStyle = MaterialTheme.typography.bodySmall
        Text(
          text = summary,
          style = bodyStyle.copy(lineHeight = bodyStyle.fontSize * 1.38f),
          color = palette.textPrimary,
          maxLines = if (expanded) Int.MAX_VALUE else collapsedMaxLines,
          overflow = TextOverflow.Ellipsis,
          onTextLayout = { result -> if (!expanded) summaryOverflows = result.hasVisualOverflow },
          modifier = if (summaryTag != null) Modifier.testTag(summaryTag) else Modifier,
        )
      }

      alwaysVisibleContent?.invoke(this)

      if (expanded) {
        expandedContent?.invoke(this)
      }
    }
  }
}
