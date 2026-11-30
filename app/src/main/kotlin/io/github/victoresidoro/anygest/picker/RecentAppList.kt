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

import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import io.github.victoresidoro.anygest.service.RecentApps
import io.github.victoresidoro.anygest.setup.SetupFactsReader

/**
 * The apps for AnyGest's own Recents list, newest first, from the same usage events the
 * app-switch gesture reads. Android gives no app the system's task list, so this is the
 * closest an app can get: the apps that were in front, hours back.
 */
internal object RecentAppList {

    /** How far back the list looks. */
    private const val WINDOW_MS = 12L * 60L * 60L * 1000L

    /** Null when usage access is not granted, so the screen can say so instead of looking empty. */
    fun load(context: Context): List<String>? {
        if (!SetupFactsReader.hasUsageAccess(context)) return null
        val usage = context.getSystemService(Context.USAGE_STATS_SERVICE) as? UsageStatsManager
            ?: return null
        val now = System.currentTimeMillis()
        val events = runCatching { usage.queryEvents(now - WINDOW_MS, now) }.getOrNull() ?: return null
        val tracker = RecentApps(context.packageName)
        val lastResumed = HashMap<String, Long>()
        val event = UsageEvents.Event()
        while (events.hasNextEvent()) {
            events.getNextEvent(event)
            if (event.eventType == UsageEvents.Event.ACTIVITY_RESUMED) {
                val app = event.packageName ?: continue
                tracker.resumed(RecentApps.Resumed(app, event.timeStamp))
                lastResumed[app] = event.timeStamp
            }
        }
        val dismissed = dismissedAt(context)
        // The launcher has a launcher entry of its own (its settings), but it is not an app to go back to.
        val home = defaultHome(context)
        val packageManager = context.packageManager
        return tracker.order { it != home && packageManager.getLaunchIntentForPackage(it) != null }.apps
            // A card swiped away stays away until the app is opened again.
            .filter { app -> (dismissed[app] ?: 0L) < (lastResumed[app] ?: Long.MAX_VALUE) }
    }

    /** A card swiped away in the cards view. Only AnyGest's list forgets it: Android lets no app close another. */
    fun dismiss(context: Context, packageName: String) {
        preferences(context).edit().putLong(packageName, System.currentTimeMillis()).apply()
    }

    private fun dismissedAt(context: Context): Map<String, Long> {
        val cutoff = System.currentTimeMillis() - WINDOW_MS
        val saved = preferences(context)
        val stale = saved.all.filter { (it.value as? Long ?: 0L) < cutoff }.keys
        if (stale.isNotEmpty()) saved.edit().apply { stale.forEach(::remove) }.apply()
        return saved.all.mapNotNull { (key, value) -> (value as? Long)?.let { key to it } }.toMap()
    }

    private fun preferences(context: Context) =
        context.applicationContext.getSharedPreferences(DISMISSED_FILE, Context.MODE_PRIVATE)

    private const val DISMISSED_FILE = "picker_dismissed"

    private fun defaultHome(context: Context): String? {
        val home = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
        return context.packageManager.resolveActivity(home, PackageManager.MATCH_DEFAULT_ONLY)
            ?.activityInfo?.packageName
    }
}
