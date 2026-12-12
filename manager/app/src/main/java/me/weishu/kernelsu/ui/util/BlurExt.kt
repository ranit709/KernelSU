package me.weishu.kernelsu.ui.util

import me.weishu.kernelsu.ui.component.backgroundVeil
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.draw.drawWithContent
import me.weishu.kernelsu.R
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Size
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import top.yukonga.miuix.kmp.blur.BlendColorEntry
import top.yukonga.miuix.kmp.blur.BlurColors
import top.yukonga.miuix.kmp.blur.LayerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop
import top.yukonga.miuix.kmp.blur.textureBlur
import top.yukonga.miuix.kmp.shader.isRenderEffectSupported
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
internal fun rememberPicture(): DrawScope.(Size) -> Unit {
    val picture = painterResource(R.drawable.app_background)
    val veil = backgroundVeil()
    return { area ->
        val source = picture.intrinsicSize
        val scale = maxOf(area.width / source.width, area.height / source.height)
        val cropped = Size(source.width * scale, source.height * scale)
        translate((area.width - cropped.width) / 2f, (area.height - cropped.height) / 2f) {
            with(picture) { draw(cropped) }
        }
        drawRect(veil, size = area)
    }
}

@Composable
fun rememberBlurBackdrop(@Suppress("UNUSED_PARAMETER") enableBlur: Boolean): LayerBackdrop? {
    // Bars stay see-through over the picture whatever the blur setting says.
    if (!isRenderEffectSupported()) return null
    val picture = rememberPicture()
    return rememberLayerBackdrop {
        picture(size)
        drawContent()
    }
}

@Composable
fun BlurredBar(
    backdrop: LayerBackdrop?,
    blurActive: Boolean = true,
    atTop: Boolean = true,
    content: @Composable () -> Unit,
) {
    val picture = rememberPicture()
    val window = LocalWindowInfo.current.containerSize
    Box(
        modifier = if (blurActive && backdrop != null && atTop) {
            // The bar starts at the window's corner, so this lines up exactly with the screen behind it.
            Modifier
                .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                .drawWithContent {
                    clipRect {
                        picture(Size(window.width.toFloat(), window.height.toFloat()))
                    }
                    // Fade the lower edge so that scrolled content slips away softly.
                    drawRect(
                        Brush.verticalGradient(0.85f to Color.Black, 1f to Color.Transparent),
                        blendMode = BlendMode.DstIn,
                    )
                    drawContent()
                }
        } else if (blurActive && backdrop != null) {
            Modifier.textureBlur(
                backdrop = backdrop,
                shape = RectangleShape,
                blurRadius = 25f,
                colors = BlurColors(
                    blendColors = listOf(
                        BlendColorEntry(color = MiuixTheme.colorScheme.surface.copy(0.3f)),
                    ),
                ),
            )
        } else {
            Modifier
        },
    ) {
        content()
    }
}
