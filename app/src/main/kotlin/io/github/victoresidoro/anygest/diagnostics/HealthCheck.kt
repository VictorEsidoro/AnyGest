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


package io.github.victoresidoro.anygest.diagnostics

import android.accessibilityservice.AccessibilityServiceInfo
import android.content.Context
import android.os.Build
import android.view.accessibility.AccessibilityManager
import io.github.victoresidoro.anygest.navigation.NavigationMode
import io.github.victoresidoro.anygest.navigation.SystemNavigation
import io.github.victoresidoro.anygest.service.AnyGestAccessibilityService
import io.github.victoresidoro.anygest.service.AppSwitcher
import io.github.victoresidoro.anygest.service.GestureActionPerformer
import io.github.victoresidoro.anygest.service.LauncherWatch
import io.github.victoresidoro.anygest.setup.SecureSettingsAccess
import io.github.victoresidoro.anygest.setup.SetupStore

/**
 * A snapshot of the phone and of the app for the Diagnostics screen and the copied log. Nothing
 * here leaves the phone unless the user copies it.
 */
data class HealthCheck(
    val androidVersion: String,
    val apiLevel: Int,
    val maker: String,
    val device: String,
    val hyperOs: String?,
    val miui: String?,
    val navMode: NavigationMode,
    /** "hyperos" on a Xiaomi ROM, "generic-android" anywhere else. */
    val romFamily: String,
    val onXiaomi: Boolean,
    /** Who answers Home now, to set against what a launcher complains about. */
    val homeLauncher: String = UNKNOWN,
    val homeCandidates: String = UNKNOWN,
    val appVersion: String,
    val serviceListed: Boolean,
    val serviceRunning: Boolean,
    /** True once the one-time `pm grant` is in place. */
    val adbMode: Boolean,
    /** The strips in place (edge, size in pixels, age) or the reason there are none. */
    val strips: String = UNKNOWN,
    val lastActionRefusal: String?,
    /** Mostly a missing usage access, which a refused global action would not show. */
    val lastSwitchProblem: String?,
    /** Saved inside the app: a release build cannot be read through `adb run-as`. */
    val lastCrash: String?,
    /** Recent pause decisions, newest first, or null before the first. */
    val pauseNotes: String?,
    /** The system's own state, a "- name: value" line each, or null when not gathered. */
    val systemSnapshot: String? = null,
    /** Recent gestures with their timings, oldest first, or null before the first. */
    val trace: String? = null,
) {
    companion object {
        private const val UNKNOWN = "unknown"

        fun gather(context: Context): HealthCheck {
            val xiaomi = SystemNavigation.onXiaomiRom()
            return HealthCheck(
                androidVersion = Build.VERSION.RELEASE ?: UNKNOWN,
                apiLevel = Build.VERSION.SDK_INT,
                maker = Build.MANUFACTURER ?: UNKNOWN,
                device = Build.MODEL ?: UNKNOWN,
                hyperOs = SystemNavigation.hyperOsVersion(),
                miui = SystemNavigation.miuiVersion(),
                navMode = SystemNavigation.currentMode(context),
                romFamily = if (xiaomi) "hyperos" else "generic-android",
                onXiaomi = xiaomi,
                homeLauncher = LauncherWatch.homeLauncher(context),
                homeCandidates = LauncherWatch.homeCandidates(context),
                appVersion = appVersion(context),
                serviceListed = isServiceListed(context),
                serviceRunning = AnyGestAccessibilityService.isRunning(),
                adbMode = SecureSettingsAccess.canWrite(context),
                strips = AnyGestAccessibilityService.stripSummary(),
                lastActionRefusal = GestureActionPerformer.lastFailure,
                lastSwitchProblem = AppSwitcher.lastFailure,
                lastCrash = FailureLog.read(context),
                pauseNotes = SetupStore(context).pauseNotes,
                systemSnapshot = SystemSnapshot.collect(context),
                trace = Trace.report(),
            )
        }

        /**
         * Whether AnyGest is among the enabled accessibility services. Asked of the manager by
         * class name, since the secure setting's separators are not documented.
         */
        fun isServiceListed(context: Context): Boolean {
            val manager = context.getSystemService(AccessibilityManager::class.java) ?: return false
            val service = AnyGestAccessibilityService::class.java.name
            return manager.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK)
                .any { it.resolveInfo?.serviceInfo?.name == service }
        }

        private fun appVersion(context: Context): String =
            runCatching { context.packageManager.getPackageInfo(context.packageName, 0).versionName }
                .getOrNull() ?: UNKNOWN
    }
}
