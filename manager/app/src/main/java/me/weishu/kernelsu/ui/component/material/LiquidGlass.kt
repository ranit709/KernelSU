package me.weishu.kernelsu.ui.component.material

import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import me.weishu.kernelsu.ui.component.liquid.lens
import me.weishu.kernelsu.ui.component.liquid.vibrancy
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.blur.blur
import top.yukonga.miuix.kmp.blur.drawBackdrop

/** The screen's background picture, which glass cards blur and refract. */
val LocalGlassBackdrop = staticCompositionLocalOf<Backdrop?> { null }

/** Frosted, refracting pane. Does nothing where there is no backdrop to look through. */
@Composable
fun Modifier.liquidGlass(shape: Shape, tint: Color): Modifier {
    val backdrop = LocalGlassBackdrop.current ?: return this
    val surface = tint.copy(alpha = tint.alpha * 0.35f)
    val rim = Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.40f), Color.White.copy(alpha = 0.08f)))
    return this
        .drawBackdrop(
            backdrop = backdrop,
            shape = { shape },
            effects = {
                vibrancy()
                blur(6.dp.toPx(), 6.dp.toPx())
                lens(refractionHeight = 14.dp.toPx(), refractionAmount = 20.dp.toPx())
            },
            onDrawSurface = { drawRect(surface) },
        )
        .border(0.8.dp, rim, shape)
}
