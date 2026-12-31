// Copyright 2023–2026 Skip
package skip.ui

import android.content.res.Configuration
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration

/// List state for `LazyVStack`. On a television, rows just outside the viewport are composed ahead of time while the
/// UI is idle and are retained after they scroll away: D-pad focus jumps by a whole row, and composing that row
/// (typically a horizontal shelf of cards) within the scroll frame drops many frames on slow TV hardware.
@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun rememberStackListState(initialFirstVisibleItemIndex: Int): LazyListState {
    val uiMode = LocalConfiguration.current.uiMode and Configuration.UI_MODE_TYPE_MASK
    if (uiMode != Configuration.UI_MODE_TYPE_TELEVISION) {
        return rememberLazyListState(initialFirstVisibleItemIndex = initialFirstVisibleItemIndex)
    }
    val cacheWindow = remember {
        LazyLayoutCacheWindow(aheadFraction = 0.4f, behindFraction = 0.4f, isNonScrollCachingEnabled = true)
    }
    return rememberLazyListState(cacheWindow = cacheWindow, initialFirstVisibleItemIndex = initialFirstVisibleItemIndex)
}
