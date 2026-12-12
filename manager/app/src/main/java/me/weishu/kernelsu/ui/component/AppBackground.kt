package me.weishu.kernelsu.ui.component

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import me.weishu.kernelsu.R
import me.weishu.kernelsu.ui.theme.isInDarkTheme

/** Picture behind a screen, veiled so that text stays readable in both themes. */
@Composable
fun Modifier.appBackground(): Modifier {
    val veil = if (isInDarkTheme()) Color.Black.copy(alpha = 0.45f) else Color.White.copy(alpha = 0.55f)
    return this
        .paint(painterResource(R.drawable.app_background), contentScale = ContentScale.Crop)
        .background(veil)
}
