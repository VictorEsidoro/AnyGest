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

import android.content.Context
import android.view.WindowInsets
import android.view.WindowManager

/**
 * The screen the strips are laid out on, in pixels, with the navigation bar's depth on each
 * side. Read from the window metrics, which cover the whole display: the touches the tracker
 * gets are in display coordinates too.
 */
internal data class DisplayFrame(
    val screenWidth: Int,
    val screenHeight: Int,
    val density: Float,
    val barLeft: Int,
    val barRight: Int,
    val barBottom: Int,
) {
    val landscape: Boolean get() = screenWidth > screenHeight

    companion object {
        fun read(context: Context, windowManager: WindowManager): DisplayFrame {
            val window = windowManager.currentWindowMetrics
            val bar = window.windowInsets.getInsets(WindowInsets.Type.navigationBars())
            return DisplayFrame(
                screenWidth = window.bounds.width(),
                screenHeight = window.bounds.height(),
                density = context.resources.displayMetrics.density,
                barLeft = bar.left,
                barRight = bar.right,
                barBottom = bar.bottom,
            )
        }
    }
}

/** How much of the bottom edge the bottom strip covers; the corners are left to the app. */
internal data class BottomSpan(val coveredPercent: Int = 90)
