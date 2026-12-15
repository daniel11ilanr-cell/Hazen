package com.music.zenith.ui.player

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSupported
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Whether the seek bar, volume bar, timestamps and bottom row are colour-dodged
 * into the cover: the "Vibrant player controls" setting, and a platform that
 * has the dodge blend at all. Where it is false the controls fall back to the
 * additive white they always had ([plusLighter]).
 */
@Composable
internal fun rememberVibrantControls(): Boolean {
    val enabled by PlayerSettings.vibrantControls.collectAsStateWithLifecycle()
    return enabled && BlendMode.ColorDodge.isSupported()
}

/**
 * What the bars are drawn in under [vibrantChrome]. A neutral grey, so the hue
 * is all the cover's; its level sets the dodge's gain, 1 / (1 - grey): 0x84 is
 * about 2.1x. Lower than a full-strength boost on purpose, so the controls take
 * a deeper shade of the cover instead of a glaring one.
 */
internal val VibrantBarInk = Color(0xFF848484)

/** [VibrantBarInk] a step up, for the fill while it is held under a finger. */
internal val VibrantBarInkPressed = Color(0xFF909090)

/** Glyphs and text, a shade under the bars: thin strokes already read bright. */
internal val VibrantGlyphInk = Color(0xFF808080)

/** The unplayed track's share of [VibrantBarInk]. */
internal const val VIBRANT_TRACK_ALPHA = 0.5f

/**
 * Dodge multiplies, and nothing times black is still black. Laid under the
 * dodge so a control on a pure black backdrop is lifted with it rather than
 * vanishing.
 */
private const val VIBRANT_FLOOR = 0.12f

/**
 * Colour-dodges the content, drawn in one of the vibrant inks above, into what
 * is behind it, so the cover's colour comes back brighter and more saturated
 * rather than paler.
 *
 * The blend only reaches what is drawn in the same layer, so this goes outside
 * anything that fades or masks its content in a layer of its own. Callers pass
 * [rememberVibrantControls]; with it false this is a no-op and they use
 * [plusLighter] instead.
 */
internal fun Modifier.vibrantChrome(): Modifier = drawWithCache {
    val floor = obtainGraphicsLayer().apply {
        blendMode = BlendMode.Plus
        alpha = VIBRANT_FLOOR
    }
    val dodge = obtainGraphicsLayer().apply { blendMode = BlendMode.ColorDodge }
    onDrawWithContent {
        floor.record { this@onDrawWithContent.drawContent() }
        dodge.record { this@onDrawWithContent.drawContent() }
        drawLayer(floor)
        drawLayer(dodge)
    }
}
