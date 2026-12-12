package me.weishu.kernelsu.ui.component

import me.weishu.kernelsu.ui.component.material.GlassConfig
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import me.weishu.kernelsu.R
import me.weishu.kernelsu.ui.theme.isInDarkTheme

/** Wash over the picture so that text stays readable in both themes. */
@Composable
fun backgroundVeil(): Color {
    val dim = GlassConfig.dim.value
    return if (isInDarkTheme()) Color.Black.copy(alpha = dim) else Color.White.copy(alpha = (dim + 0.17f).coerceAtMost(1f))
}

/** Picture behind a screen. */
@Composable
fun Modifier.appBackground(): Modifier {
    val veil = backgroundVeil()
    // paint() does not clip, and a cropped picture would spill onto the neighbouring page.
    return this
        .clipToBounds()
        .paint(painterResource(R.drawable.app_background), contentScale = ContentScale.Crop)
        .background(veil)
}
