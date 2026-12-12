package me.weishu.kernelsu.ui.util

import me.weishu.kernelsu.ui.theme.isInDarkTheme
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
fun rememberBlurBackdrop(@Suppress("UNUSED_PARAMETER") enableBlur: Boolean): LayerBackdrop? {
    // Bars stay see-through over the picture whatever the blur setting says.
    if (!isRenderEffectSupported()) return null
    val picture = painterResource(R.drawable.app_background)
    val veil = if (isInDarkTheme()) Color.Black.copy(alpha = 0.18f) else Color.White.copy(alpha = 0.35f)
    return rememberLayerBackdrop {
        val source = picture.intrinsicSize
        val scale = maxOf(size.width / source.width, size.height / source.height)
        val cropped = Size(source.width * scale, source.height * scale)
        translate((size.width - cropped.width) / 2f, (size.height - cropped.height) / 2f) {
            with(picture) { draw(cropped) }
        }
        drawRect(veil)
        drawContent()
    }
}

@Composable
fun BlurredBar(
    backdrop: LayerBackdrop?,
    blurActive: Boolean = true,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = if (blurActive && backdrop != null) {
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
