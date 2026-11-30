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


package io.github.victoresidoro.anygest.service

import android.graphics.PixelFormat
import android.util.Log
import android.view.View
import android.view.WindowManager

/**
 * An overlay that only paints, for the shape drawn under the finger. Touches always pass
 * through it, and it is kept fully transparent while nothing is painted: the system drops a
 * replayed touch that lands under a visible window.
 *
 * It is laid out in display coordinates, so a raw touch position needs no conversion.
 */
internal class QuietWindow(
    private val windowManager: WindowManager,
    val view: View,
    private val name: String,
    private val widthPx: Int,
    private val heightPx: Int,
    private val gravity: Int,
    private val yPx: Int = 0,
) {
    private var added = false

    fun attach() {
        val flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
            WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
            WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        val params = WindowManager.LayoutParams(
            widthPx,
            heightPx,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            flags,
            PixelFormat.TRANSLUCENT,
        ).apply {
            gravity = this@QuietWindow.gravity
            y = yPx
            fitInsetsTypes = 0
            alpha = 0f
        }
        added = runCatching { windowManager.addView(view, params) }
            .onFailure { Log.e(TAG, "$name overlay refused by the window manager", it) }
            .isSuccess
    }

    fun detach() {
        if (!added) return
        added = false
        runCatching { windowManager.removeView(view) }
    }

    /** Makes the whole overlay visible or transparent; repeating the current state costs nothing. */
    fun setLit(lit: Boolean) {
        if (!added) return
        val params = view.layoutParams as? WindowManager.LayoutParams ?: return
        val alpha = if (lit) 1f else 0f
        if (params.alpha == alpha) return
        params.alpha = alpha
        runCatching { windowManager.updateViewLayout(view, params) }
    }

    private companion object {
        const val TAG = "AnyGest"
    }
}
