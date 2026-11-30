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
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceAtLeast
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import androidx.compose.ui.zIndex
import io.github.victoresidoro.anygest.R
import io.github.victoresidoro.anygest.ui.theme.AnyGestTheme
import kotlin.math.absoluteValue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * AnyGest's Recents as a horizontal carousel of cards, the newest on the right as on the iPhone.
 * Each card is drawn from the app's own icon (its colour, its logo large in the middle, its
 * name), so nothing is ever captured from the screen. A tap opens the app directly, by the
 * ordinary launch path; a card swiped up leaves AnyGest's list until the app is used again.
 *
 * The window is translucent, so the app that was in front stays visible, dimmed and, where the
 * system allows, blurred.
 */
class AppCardsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            window.attributes = window.attributes.also { it.blurBehindRadius = BLUR_RADIUS }
        }
        setContent {
            AnyGestTheme {
                CardsScreen(onPick = ::launch, onClose = ::finish)
            }
        }
    }

    override fun onStop() {
        super.onStop()
        finish()
    }

    private fun launch(packageName: String) {
        val intent = packageManager.getLaunchIntentForPackage(packageName)
        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            runCatching { startActivity(intent) }
                .onFailure { Log.w(TAG, "cards: starting $packageName threw ${it.javaClass.name}", it) }
        }
        finish()
    }

    companion object {
        private const val TAG = "AnyGest"
        private const val BLUR_RADIUS = 60

        /** From the service; false when the system refused to start it. */
        fun open(context: Context): Boolean = runCatching {
            context.startActivity(
                Intent(context, AppCardsActivity::class.java)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK),
            )
        }.onFailure { Log.w(TAG, "cards: could not open", it) }.isSuccess
    }
}

@Composable
private fun CardsScreen(onPick: (String) -> Unit, onClose: () -> Unit) {
    val context = LocalContext.current
    val loaded by produceState<Result<List<String>?>?>(initialValue = null) {
        // Oldest on the left, newest on the right.
        value = Result.success(withContext(Dispatchers.IO) { RecentAppList.load(context)?.reversed() })
    }
    // The dimmed background closes the view, like tapping beside the cards in the system's Recents.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = SCRIM_ALPHA))
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null, onClick = onClose),
        contentAlignment = Alignment.Center,
    ) {
        val result = loaded ?: return@Box
        val apps = result.getOrNull()
        when {
            apps == null -> Message(stringResource(R.string.picker_no_usage_access)) {
                TextButton(onClick = {
                    runCatching {
                        context.startActivity(
                            Intent(android.provider.Settings.ACTION_USAGE_ACCESS_SETTINGS)
                                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                        )
                    }
                    onClose()
                }) { Text(stringResource(R.string.action_grant_usage_access), color = Color.White) }
            }
            apps.isEmpty() -> Message(stringResource(R.string.picker_empty)) {}
            else -> Carousel(apps, onPick, onDismiss = { RecentAppList.dismiss(context, it) })
        }
    }
}

@Composable
private fun Message(text: String, action: @Composable () -> Unit) = Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    modifier = Modifier.safeDrawingPadding().padding(32.dp),
) {
    Text(text = text, color = Color.White, textAlign = TextAlign.Justify, style = MaterialTheme.typography.bodyLarge)
    action()
}

@Composable
private fun Carousel(initial: List<String>, onPick: (String) -> Unit, onDismiss: (String) -> Unit) {
    val apps = remember { mutableStateListOf<String>().apply { addAll(initial) } }
    // Starts on the app before the one in front, the usual reason to open Recents.
    val pager = rememberPagerState(initialPage = (initial.size - 2).coerceAtLeast(0)) { apps.size }
    val entrance = remember { Animatable(0f) }
    LaunchedEffect(Unit) { entrance.animateTo(1f, tween(ENTRANCE_MS)) }
    BoxWithConstraints(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        // Cards keep the screen's proportions, as the system's do.
        val aspect = maxHeight / maxWidth.coerceAtLeast(1.dp)
        val cardWidth = maxWidth * CARD_WIDTH_SHARE
        val side = (maxWidth - cardWidth) / 2
        val cardWidthPx = with(LocalDensity.current) { cardWidth.toPx() }
        HorizontalPager(
            state = pager,
            contentPadding = PaddingValues(horizontal = side),
            // The stacked neighbours reach past the viewport, so they are composed ahead.
            beyondViewportPageCount = 3,
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    alpha = entrance.value
                    translationY = (1f - entrance.value) * ENTRANCE_RISE_PX
                    val start = lerp(ENTRANCE_SCALE, 1f, entrance.value)
                    scaleX = start
                    scaleY = start
                },
        ) { page ->
            val app = apps.getOrNull(page) ?: return@HorizontalPager
            // Positive for cards left of the centre one, negative for those right of it.
            val signed = (pager.currentPage - page + pager.currentPageOffsetFraction).coerceIn(-1f, STACK_DEPTH)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                // Stacked as in the system's Recents: the older cards on the left slide in under
                // the one in the middle and peek out, while a newer card on the right keeps its
                // place and slides over the stack as it comes in. Each card is on top of the
                // ones on its left.
                modifier = Modifier
                    .zIndex(page.toFloat())
                    .graphicsLayer {
                        val under = signed.coerceAtLeast(0f)
                        translationX = under * cardWidthPx * STACK_OVERLAP
                        val scale = lerp(1f, SIDE_SCALE, under.coerceAtMost(1f))
                        scaleX = scale
                        scaleY = scale
                    },
            ) {
                AppCard(
                    packageName = app,
                    width = cardWidth,
                    aspect = aspect,
                    onClick = { onPick(app) },
                    onSwipedAway = {
                        apps.remove(app)
                        onDismiss(app)
                    },
                )
            }
        }
    }
}

@Composable
private fun AppCard(
    packageName: String,
    width: Dp,
    aspect: Float,
    onClick: () -> Unit,
    onSwipedAway: () -> Unit,
) {
    val context = LocalContext.current
    val density = LocalDensity.current
    val logoPx = with(density) { (width * LOGO_SHARE).roundToPx() }
    val look by produceState<CardLook?>(initialValue = null, packageName) {
        value = withContext(Dispatchers.IO) { CardLooks.of(context, packageName, logoPx) }
    }
    val lift = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    var gone by remember { mutableStateOf(false) }
    val awayPx = with(density) { DISMISS_DISTANCE_DP.dp.toPx() }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .graphicsLayer {
                translationY = lift.value
                alpha = 1f - (-lift.value / (awayPx * 3)).coerceIn(0f, 1f)
            }
            .pointerInput(packageName) {
                detectVerticalDragGestures(
                    onDragEnd = {
                        scope.launch {
                            if (-lift.value > awayPx) {
                                gone = true
                                lift.animateTo(-size.height * 1.2f, tween(SWIPE_OUT_MS))
                                onSwipedAway()
                            } else {
                                lift.animateTo(0f, tween(SWIPE_BACK_MS))
                            }
                        }
                    },
                    onDragCancel = { scope.launch { lift.animateTo(0f, tween(SWIPE_BACK_MS)) } },
                ) { change, dragAmount ->
                    if (gone) return@detectVerticalDragGestures
                    change.consume()
                    // Only upwards: a card pulled down springs back.
                    scope.launch { lift.snapTo((lift.value + dragAmount).coerceAtMost(0f)) }
                }
            },
    ) {
        // The app's icon and name above the card, as on the iPhone.
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.width(width)) {
            look?.logo?.let {
                Image(
                    bitmap = it.asImageBitmap(),
                    contentDescription = null,
                    filterQuality = FilterQuality.High,
                    modifier = Modifier.size(22.dp),
                )
                Spacer(Modifier.width(8.dp))
            }
            Text(
                text = look?.label.orEmpty(),
                color = Color.White,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Spacer(Modifier.height(10.dp))
        val color = look?.color?.let(::Color) ?: Color.DarkGray
        val onColor = look?.onColor?.let(::Color) ?: Color.White
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .width(width)
                .height(width * aspect)
                .clip(RoundedCornerShape(CARD_CORNER_DP.dp))
                .background(color)
                .clickable(onClick = onClick),
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                look?.logo?.let {
                    // Drawn at exactly the pixels it was rendered at, so nothing is rescaled.
                    Image(
                        bitmap = it.asImageBitmap(),
                        contentDescription = null,
                        filterQuality = FilterQuality.High,
                        modifier = Modifier.size(with(density) { it.width.toDp() }),
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    text = look?.label.orEmpty(),
                    color = onColor,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 16.dp),
                )
            }
        }
    }
}

private const val SCRIM_ALPHA = 0.55f
private const val CARD_WIDTH_SHARE = 0.62f
private const val CARD_CORNER_DP = 28
/** Share of the card width the icon takes. */
private const val LOGO_SHARE = 0.5f
private const val SIDE_SCALE = 0.9f
/** Share of a card's width an older neighbour slides in by, so it peeks out from under the next. */
private const val STACK_OVERLAP = 0.6f
/** How many older cards are drawn peeking out of the stack. */
private const val STACK_DEPTH = 3f
private const val ENTRANCE_MS = 220
private const val ENTRANCE_SCALE = 0.92f
private const val ENTRANCE_RISE_PX = 120f
private const val DISMISS_DISTANCE_DP = 120
private const val SWIPE_OUT_MS = 180
private const val SWIPE_BACK_MS = 160
