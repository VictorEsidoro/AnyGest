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
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Handler
import android.provider.Settings
import io.github.victoresidoro.anygest.diagnostics.Trace
import io.github.victoresidoro.anygest.navigation.SystemNavigation
import io.github.victoresidoro.anygest.setup.SecureSettingsAccess

/**
 * Hides the "app inside another app" flash when an app is picked from Recents while a third-party
 * launcher is the default Home (ADB mode only).
 *
 * With another launcher as Home, the HyperOS launcher opens Recents as an ordinary activity and
 * never starts the recents animation, so picking a card is played by the stock task transition,
 * which shows the two apps stacked. The scales that drive that transition are lowered (to the
 * values chosen in the app, 0 by default) only while Recents is open and put back as soon as
 * another app is in front.
 *
 * The scales are global settings, so everything here is built to give them back: the originals
 * are written to disk before the first change, a timeout ends any session, and a service that
 * starts again restores what an earlier run left behind.
 */
internal class RecentsExitGuard(
    context: Context,
    private val handler: Handler,
    private val pause: () -> PauseController?,
) {
    private val context = context.applicationContext
    private val preferences = this.context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    private var active = false
    private var scaled = false
    private var transitionScale = 0f
    private var windowScale = 0f
    private val applyScale = Runnable { setScales() }
    private val finish = Runnable { end("window left Recents") }
    private val timeout = Runnable { end("timeout") }

    /** A run that died with the scales at 0 leaves the originals on disk: put them back. */
    fun restoreLeftovers() {
        if (preferences.getBoolean(KEY_PENDING, false)) restoreOriginals("left over from an earlier run")
    }

    /**
     * Recents was just asked for through AnyGest. [transition] and [window] are the scales used
     * while it is open, as chosen in the app.
     */
    fun recentsOpened(transition: Float, window: Float) {
        if (!worthwhile()) return
        transitionScale = transition
        windowScale = window
        if (!active) {
            active = true
            saveOriginals()
            pause()?.holdWide(true)
        }
        handler.removeCallbacks(finish)
        handler.removeCallbacks(applyScale)
        handler.removeCallbacks(timeout)
        // After the entry: it is already right, and a 0 scale would cut it short.
        handler.postDelayed(applyScale, ENTRY_MS)
        handler.postDelayed(timeout, SESSION_MAX_MS)
    }

    /** A window came to the front. Anything but the launcher or the system UI ends Recents. */
    fun windowShown(packageName: String) {
        if (!active) return
        if (packageName == SYSTEM_LAUNCHER || packageName in IGNORED) return
        if (!scaled) {
            // Left Recents before the scales were touched: nothing to hide, nothing to undo.
            end("left before scaling")
            return
        }
        handler.removeCallbacks(finish)
        handler.postDelayed(finish, RESTORE_DELAY_MS)
    }

    fun stop() {
        if (active) end("service stopped")
    }

    private fun end(reason: String) {
        handler.removeCallbacks(applyScale)
        handler.removeCallbacks(finish)
        handler.removeCallbacks(timeout)
        active = false
        pause()?.holdWide(false)
        if (scaled || preferences.getBoolean(KEY_PENDING, false)) restoreOriginals(reason)
    }

    private fun worthwhile(): Boolean =
        SecureSettingsAccess.canWrite(context) &&
            SystemNavigation.onXiaomiRom() &&
            defaultHome()?.let { it != SYSTEM_LAUNCHER } == true

    private fun defaultHome(): String? {
        val home = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
        return context.packageManager.resolveActivity(home, PackageManager.MATCH_DEFAULT_ONLY)
            ?.activityInfo?.packageName
    }

    private fun saveOriginals() {
        // Never overwrite saved originals with the zeros of a session that did not finish.
        if (preferences.getBoolean(KEY_PENDING, false)) return
        preferences.edit()
            .putFloat(KEY_TRANSITION, read(Settings.Global.TRANSITION_ANIMATION_SCALE))
            .putFloat(KEY_WINDOW, read(Settings.Global.WINDOW_ANIMATION_SCALE))
            .putBoolean(KEY_PENDING, true)
            .commit()
    }

    private fun read(key: String): Float =
        runCatching { Settings.Global.getFloat(context.contentResolver, key) }.getOrDefault(1f)

    private fun setScales() {
        if (!active) return
        val written = runCatching {
            val resolver = context.contentResolver
            Settings.Global.putFloat(resolver, Settings.Global.TRANSITION_ANIMATION_SCALE, transitionScale)
            Settings.Global.putFloat(resolver, Settings.Global.WINDOW_ANIMATION_SCALE, windowScale)
            true
        }.getOrDefault(false)
        scaled = written
        Trace.note("recents exit guard: scales set to $transitionScale/$windowScale -> $written")
    }

    private fun restoreOriginals(reason: String) {
        val transition = preferences.getFloat(KEY_TRANSITION, 1f)
        val window = preferences.getFloat(KEY_WINDOW, 1f)
        val written = runCatching {
            val resolver = context.contentResolver
            Settings.Global.putFloat(resolver, Settings.Global.TRANSITION_ANIMATION_SCALE, transition)
            Settings.Global.putFloat(resolver, Settings.Global.WINDOW_ANIMATION_SCALE, window)
            true
        }.getOrDefault(false)
        scaled = false
        // Kept on disk when the write failed, so the next start tries again.
        if (written) preferences.edit().putBoolean(KEY_PENDING, false).commit()
        Trace.note("recents exit guard: scales back to $transition/$window ($reason) -> $written")
    }

    private companion object {
        const val FILE = "recents_exit_guard"
        const val KEY_PENDING = "pending"
        const val KEY_TRANSITION = "transition"
        const val KEY_WINDOW = "window"
        const val SYSTEM_LAUNCHER = "com.mi.android.globallauncher"
        val IGNORED = setOf("com.android.systemui", "android")
        const val ENTRY_MS = 800L
        const val RESTORE_DELAY_MS = 600L
        const val SESSION_MAX_MS = 90_000L
    }
}
