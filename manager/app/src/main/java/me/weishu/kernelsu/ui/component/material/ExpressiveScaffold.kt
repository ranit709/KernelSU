package me.weishu.kernelsu.ui.component.material

import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop
import top.yukonga.miuix.kmp.blur.layerBackdrop
import top.yukonga.miuix.kmp.shader.isRenderEffectSupported
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.foundation.layout.Box
import me.weishu.kernelsu.ui.component.appBackground
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.FabPosition
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun ExpressiveScaffold(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    snackbarHost: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainer,
    contentColor: Color = contentColorFor(containerColor),
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable (PaddingValues) -> Unit,
) {
    // Android 12+ can blur; older versions keep solid cards.
    val backdrop = if (GlassConfig.enabled && isRenderEffectSupported()) rememberLayerBackdrop() else null
    Box(modifier = modifier, propagateMinConstraints = true) {
        Box(
            Modifier
                .matchParentSize()
                .then(if (backdrop != null) Modifier.layerBackdrop(backdrop) else Modifier)
                .appBackground()
        )
        CompositionLocalProvider(LocalGlassBackdrop provides backdrop) {
            Scaffold(
                topBar = topBar,
                bottomBar = bottomBar,
                snackbarHost = snackbarHost,
                floatingActionButton = floatingActionButton,
                floatingActionButtonPosition = floatingActionButtonPosition,
                containerColor = Color.Transparent,
                contentColor = contentColor,
                contentWindowInsets = contentWindowInsets,
                content = content,
            )
        }
    }
}

@Composable
fun expressiveTopAppBarColors(
    containerColor: Color = Color.Transparent,
    scrolledContainerColor: Color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.7f),
): TopAppBarColors = TopAppBarDefaults.topAppBarColors(
    containerColor = containerColor,
    scrolledContainerColor = scrolledContainerColor,
)
