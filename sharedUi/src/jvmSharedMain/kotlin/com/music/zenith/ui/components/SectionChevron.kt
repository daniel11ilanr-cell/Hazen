package com.music.zenith.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp

/**
 * The ">" that sits right after a section's title when the section has a page
 * of its own, in place of a "Show all" label at the far end of the row — the way
 * Apple Music marks "Top Songs >" and "Singles & EPs >".
 *
 * Sized from the title's font size so it keeps the same proportion to the words
 * whichever heading it follows, and drawn as a bold, round-ended stroke.
 */
@Composable
fun SectionChevron(
    color: Color,
    fontSize: TextUnit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    val density = LocalDensity.current
    val titleSize = if (fontSize.isSp) with(density) { fontSize.toDp() } else 22.dp
    val height = titleSize * CHEVRON_HEIGHT_TO_FONT
    Canvas(
        modifier = modifier
            .size(width = height * CHEVRON_WIDTH_TO_HEIGHT, height = height)
            .then(
                if (contentDescription != null) {
                    Modifier.semantics { this.contentDescription = contentDescription }
                } else {
                    Modifier
                },
            ),
    ) {
        val strokeWidth = size.height * CHEVRON_STROKE_TO_HEIGHT
        // Inset by half the pen so the rounded ends stay inside the box.
        val inset = strokeWidth / 2f
        val chevron = Path().apply {
            moveTo(inset, inset)
            lineTo(size.width - inset, size.height / 2f)
            lineTo(inset, size.height - inset)
        }
        drawPath(
            path = chevron,
            color = color,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round),
        )
    }
}

/** The chevron's height against the title's font size. */
private const val CHEVRON_HEIGHT_TO_FONT = 0.74f

/** Its width against its own height. */
private const val CHEVRON_WIDTH_TO_HEIGHT = 0.6f

/** The pen's thickness against the chevron's height. */
private const val CHEVRON_STROKE_TO_HEIGHT = 0.19f
