package me.weishu.kernelsu.ui.component.material

import top.yukonga.miuix.kmp.blur.colorControls
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import me.weishu.kernelsu.ui.component.liquid.lens
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.blur.blur
import top.yukonga.miuix.kmp.blur.drawBackdrop

/** The screen's background picture, which glass cards blur and refract. */
val LocalGlassBackdrop = staticCompositionLocalOf<Backdrop?> { null }

/** Frosted, refracting pane. Does nothing where there is no backdrop to look through. */
@Composable
fun Modifier.liquidGlass(shape: Shape, tint: Color): Modifier {
    val backdrop = LocalGlassBackdrop.current ?: return this
    val surface = tint.copy(alpha = tint.alpha * GlassConfig.opacity.value)
    val edge = GlassConfig.border.value
    val rim = Brush.verticalGradient(listOf(Color.White.copy(alpha = edge), Color.White.copy(alpha = edge * 0.2f)))
    val blurRadius = GlassConfig.blur.value
    val bend = GlassConfig.refraction.value
    val colorful = GlassConfig.saturation.value
    return this
        .drawBackdrop(
            backdrop = backdrop,
            shape = { shape },
            effects = {
                colorControls(brightness = 0f, contrast = 1f, saturation = colorful)
                if (blurRadius > 0f) blur(blurRadius.dp.toPx(), blurRadius.dp.toPx())
                lens(refractionHeight = (bend * 0.7f).dp.toPx(), refractionAmount = bend.dp.toPx())
            },
            onDrawSurface = { drawRect(surface) },
        )
        .border(0.8.dp, rim, shape)
}
