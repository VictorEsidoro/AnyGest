// Copyright (C) 2026  Victor Eduardo (@victoresidoro)
//
// This file is part of AnyGest, based on HyperGesture.
//
// This program is free software: you can redistribute it and/or modify
// it under the terms of the GNU General Public License as published by
// the Free Software Foundation, either version 3 of the License, or
// (at your option) any later version.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
// GNU General Public License for more details.
//
// You should have received a copy of the GNU General Public License
// along with this program.  If not, see <https://www.gnu.org/licenses/>.


package io.github.victoresidoro.anygest.picker

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.drawable.AdaptiveIconDrawable
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.os.Build
import android.util.DisplayMetrics
import androidx.annotation.RequiresApi
import androidx.core.graphics.ColorUtils
import androidx.core.graphics.createBitmap

/** What a card in AnyGest's Recents shows for one app: its name, its colour and its logo. */
internal class CardLook(val label: String, val color: Int, val onColor: Int, val logo: Bitmap?)

/**
 * Builds a card from the app's own icon, so no screenshot is ever taken.
 *
 * An adaptive icon (almost every app today) has two layers. The card takes the background layer's
 * colour and shows only the foreground, the logo itself, so there is no icon shape or outline on
 * the card. An old single-layer icon is drawn whole, on the colour the app chose for its splash
 * screen or, when it chose none, its most common saturated colour. Either way the drawing comes
 * from the densest version the app ships, at the size it is shown, so a vector logo is sharp.
 */
internal object CardLooks {

    fun of(context: Context, packageName: String, logoPx: Int): CardLook {
        val packageManager = context.packageManager
        val label = runCatching {
            packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString()
        }.getOrDefault(packageName)
        val icon = sharpestIcon(context, packageName) ?: return look(label, Color.DKGRAY, null)
        if (icon is AdaptiveIconDrawable) {
            // The foreground spans 108 units of which the middle 72 are the logo, so drawing it
            // 1.5 times the logo size leaves the logo itself at logoPx.
            val logo = icon.foreground?.let { render(it, (logoPx * FOREGROUND_SCALE).toInt()) }
            return look(label, icon.background?.let(::colorOf) ?: Color.WHITE, logo)
        }
        val logo = render(icon, logoPx)
        val splash = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) splashColor(context, packageName) else null
        val color = splash?.takeUnless(::isNeutral) ?: logo?.let(::dominant) ?: Color.DKGRAY
        return look(label, color, logo)
    }

    /**
     * The app's icon from its densest resources: the one the system hands out is the screen's
     * density, which a large card would have to enlarge and blur.
     */
    private fun sharpestIcon(context: Context, packageName: String): Drawable? {
        val packageManager = context.packageManager
        val dense = runCatching {
            val info = packageManager.getApplicationInfo(packageName, 0)
            if (info.icon == 0) return@runCatching null
            packageManager.getResourcesForApplication(info)
                .getDrawableForDensity(info.icon, DisplayMetrics.DENSITY_XXXHIGH, null)
        }.getOrNull()
        return dense ?: runCatching { packageManager.getApplicationIcon(packageName) }.getOrNull()
    }

    private fun look(label: String, color: Int, logo: Bitmap?): CardLook {
        val opaque = ColorUtils.setAlphaComponent(color, 255)
        val onColor = if (ColorUtils.calculateLuminance(opaque) > LIGHT_LUMINANCE) DARK_TEXT else Color.WHITE
        return CardLook(label, opaque, onColor, logo)
    }

    private fun colorOf(drawable: Drawable): Int =
        if (drawable is ColorDrawable) drawable.color else render(drawable, SAMPLE_PX)?.let(::average) ?: Color.WHITE

    private fun render(drawable: Drawable, size: Int): Bitmap? = runCatching {
        val bitmap = createBitmap(size, size)
        drawable.setBounds(0, 0, size, size)
        drawable.draw(Canvas(bitmap))
        bitmap
    }.getOrNull()

    /** The splash screen background the app's launch activity asks for, if it asks for one. */
    @RequiresApi(Build.VERSION_CODES.S)
    private fun splashColor(context: Context, packageName: String): Int? = runCatching {
        val packageManager = context.packageManager
        val launch = packageManager.getLaunchIntentForPackage(packageName)?.component ?: return null
        val info = packageManager.getActivityInfo(launch, 0)
        val theme = info.themeResource.takeIf { it != 0 } ?: info.applicationInfo.theme
        if (theme == 0) return null
        val other = context.createPackageContext(packageName, 0)
        other.setTheme(theme)
        val values = other.theme.obtainStyledAttributes(intArrayOf(android.R.attr.windowSplashScreenBackground))
        try {
            if (values.hasValue(0)) values.getColor(0, Color.TRANSPARENT).takeIf { Color.alpha(it) > 0 } else null
        } finally {
            values.recycle()
        }
    }.getOrNull()

    private fun isNeutral(color: Int): Boolean {
        val hsl = FloatArray(3)
        ColorUtils.colorToHSL(color, hsl)
        return hsl[1] < NEUTRAL_SATURATION || hsl[2] > 0.92f || hsl[2] < 0.08f
    }

    private fun average(bitmap: Bitmap): Int {
        var r = 0L
        var g = 0L
        var b = 0L
        var n = 0L
        forEachOpaque(bitmap) { color ->
            r += Color.red(color)
            g += Color.green(color)
            b += Color.blue(color)
            n++
        }
        if (n == 0L) return Color.WHITE
        return Color.rgb((r / n).toInt(), (g / n).toInt(), (b / n).toInt())
    }

    /** The average of the most common hue among the saturated pixels, or of all of them when few are. */
    private fun dominant(bitmap: Bitmap): Int {
        val small = Bitmap.createScaledBitmap(bitmap, SAMPLE_PX, SAMPLE_PX, true)
        val buckets = Array(HUE_BUCKETS) { LongArray(4) }
        var opaque = 0
        var saturated = 0
        val hsl = FloatArray(3)
        forEachOpaque(small) { color ->
            opaque++
            ColorUtils.colorToHSL(color, hsl)
            if (hsl[1] > 0.3f && hsl[2] in 0.15f..0.85f) {
                saturated++
                val bucket = buckets[((hsl[0] / 360f) * HUE_BUCKETS).toInt().coerceIn(0, HUE_BUCKETS - 1)]
                bucket[0] += Color.red(color)
                bucket[1] += Color.green(color)
                bucket[2] += Color.blue(color)
                bucket[3]++
            }
        }
        if (opaque == 0 || saturated < opaque * MIN_SATURATED_SHARE) return average(small)
        val best = buckets.maxBy { it[3] }
        return Color.rgb((best[0] / best[3]).toInt(), (best[1] / best[3]).toInt(), (best[2] / best[3]).toInt())
    }

    private inline fun forEachOpaque(bitmap: Bitmap, action: (Int) -> Unit) {
        val pixels = IntArray(bitmap.width * bitmap.height)
        bitmap.getPixels(pixels, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
        for (color in pixels) if (Color.alpha(color) > OPAQUE_ALPHA) action(color)
    }

    /** Size of an adaptive foreground relative to its visible logo (108 / 72). */
    const val FOREGROUND_SCALE = 1.5f
    private const val SAMPLE_PX = 32
    private const val HUE_BUCKETS = 12
    private const val MIN_SATURATED_SHARE = 0.15f
    private const val OPAQUE_ALPHA = 200
    private const val NEUTRAL_SATURATION = 0.15f
    private const val LIGHT_LUMINANCE = 0.6
    private val DARK_TEXT = Color.rgb(0x1B, 0x1B, 0x1F)
}
