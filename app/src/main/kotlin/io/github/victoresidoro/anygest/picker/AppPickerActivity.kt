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
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import io.github.victoresidoro.anygest.R
import io.github.victoresidoro.anygest.ui.theme.AnyGestTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * AnyGest's own Recents: the recent apps as icons, opened directly on a tap.
 *
 * Picking a card in the HyperOS Recents while a third-party launcher is Home plays the stock
 * task transition (the two apps shown stacked). An app started from here takes the ordinary
 * launch path, the same one the app-switch gesture uses, and animates as any app opening does.
 */
class AppPickerActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnyGestTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    PickerScreen(onPick = ::launch, onClose = ::finish)
                }
            }
        }
    }

    // Leaving the list any way (Home, Back, another app) closes it; it is never kept around.
    override fun onStop() {
        super.onStop()
        finish()
    }

    private fun launch(packageName: String) {
        val intent = packageManager.getLaunchIntentForPackage(packageName)
        if (intent == null) {
            finish()
            return
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        runCatching { startActivity(intent) }
            .onFailure { Log.w(TAG, "app list: starting $packageName threw ${it.javaClass.name}", it) }
        finish()
    }

    companion object {
        private const val TAG = "AnyGest"

        /** From the service; false when the system refused to start it. */
        fun open(context: Context): Boolean = runCatching {
            context.startActivity(
                Intent(context, AppPickerActivity::class.java)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK),
            )
        }.onFailure { Log.w(TAG, "app list: could not open", it) }.isSuccess
    }
}

@Composable
private fun PickerScreen(onPick: (String) -> Unit, onClose: () -> Unit) {
    val context = LocalContext.current
    // Null while loading; then the list, or null inside the result when usage access is missing.
    val loaded by produceState<Result<List<String>?>?>(initialValue = null) {
        value = Result.success(withContext(Dispatchers.IO) { RecentAppList.load(context) })
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(horizontal = 16.dp),
    ) {
        Text(
            text = stringResource(R.string.picker_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 24.dp, bottom = 16.dp),
        )
        val apps = loaded?.getOrNull()
        when {
            loaded == null -> Unit
            apps == null -> NoUsageAccess(onClose)
            apps.isEmpty() -> Text(
                text = stringResource(R.string.picker_empty),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Justify,
            )
            else -> LazyVerticalGrid(
                columns = GridCells.Fixed(COLUMNS),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize(),
            ) {
                items(apps, key = { it }) { app -> AppCell(app) { onPick(app) } }
            }
        }
    }
}

@Composable
private fun NoUsageAccess(onClose: () -> Unit) {
    val context = LocalContext.current
    Column {
        Text(
            text = stringResource(R.string.picker_no_usage_access),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Justify,
        )
        Spacer(Modifier.height(8.dp))
        TextButton(onClick = {
            runCatching {
                context.startActivity(
                    Intent(android.provider.Settings.ACTION_USAGE_ACCESS_SETTINGS)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                )
            }
            onClose()
        }) { Text(stringResource(R.string.action_grant_usage_access)) }
    }
}

private class AppLook(val label: String, val icon: ImageBitmap?)

@Composable
private fun AppCell(packageName: String, onClick: () -> Unit) {
    val context = LocalContext.current
    val iconPx = with(LocalDensity.current) { ICON_DP.dp.roundToPx() }
    val look by produceState<AppLook?>(initialValue = null, packageName) {
        value = withContext(Dispatchers.IO) { lookOf(context, packageName, iconPx) }
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
    ) {
        Box(modifier = Modifier.size(ICON_DP.dp), contentAlignment = Alignment.Center) {
            look?.icon?.let { Image(bitmap = it, contentDescription = null, modifier = Modifier.size(ICON_DP.dp)) }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = look?.label.orEmpty(),
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
        )
    }
}

private fun lookOf(context: Context, packageName: String, iconPx: Int): AppLook {
    val packageManager = context.packageManager
    val label = runCatching {
        packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString()
    }.getOrDefault(packageName)
    val icon = runCatching {
        packageManager.getApplicationIcon(packageName).toBitmap(iconPx, iconPx).asImageBitmap()
    }.getOrNull()
    return AppLook(label, icon)
}

private const val COLUMNS = 4
private const val ICON_DP = 56
