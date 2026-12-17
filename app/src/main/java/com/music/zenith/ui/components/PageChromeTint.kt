package com.music.zenith.ui.components

import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.ui.graphics.Color

/**
 * Warna latar halaman detail yang sebenarnya dipakai halaman itu sendiri.
 * Fade atas/bawah di level app membacanya supaya warnanya sama dengan halaman,
 * bukan dihitung ulang dari sumber lain.
 */
object PageChromeTint {
    private val tints = mutableStateMapOf<String, Color>()

    fun set(pageId: String, color: Color) {
        if (tints[pageId] != color) tints[pageId] = color
    }

    fun of(pageId: String): Color? = tints[pageId]

    private val lightCovers = mutableStateMapOf<String, Boolean>()

    /**
     * For a page painted in its cover's colour: [light] says whether the bars over
     * it need dark icons, and is null until the cover has been read.
     */
    fun setCover(pageId: String, color: Color, light: Boolean?) {
        set(pageId, color)
        if (light != null && lightCovers[pageId] != light) lightCovers[pageId] = light
    }

    fun isLightCover(pageId: String): Boolean? = lightCovers[pageId]
}