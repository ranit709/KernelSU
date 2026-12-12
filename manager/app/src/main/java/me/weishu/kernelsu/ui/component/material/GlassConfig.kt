package me.weishu.kernelsu.ui.component.material

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import me.weishu.kernelsu.R
import me.weishu.kernelsu.ksuApp

/** User's liquid glass choices. Compose state, so every pane redraws as a slider moves. */
object GlassConfig {
    private val prefs by lazy { ksuApp.getSharedPreferences("glass", Context.MODE_PRIVATE) }

    class Option(val key: String, val label: Int, val default: Float, val range: ClosedFloatingPointRange<Float>) {
        private var state by mutableStateOf<Float?>(null)
        var value: Float
            get() = state ?: prefs.getFloat(key, default).coerceIn(range)
            set(new) {
                state = new
                prefs.edit().putFloat(key, new).apply()
            }
    }

    val opacity = Option("opacity", R.string.glass_opacity, 0.35f, 0f..1f)
    val blur = Option("blur", R.string.glass_blur, 6f, 0f..30f)
    val refraction = Option("refraction", R.string.glass_refraction, 20f, 0f..40f)
    val border = Option("border", R.string.glass_border, 0.40f, 0f..1f)
    val saturation = Option("saturation", R.string.glass_saturation, 1.5f, 0f..3f)
    val dim = Option("dim", R.string.glass_dim, 0.18f, 0f..0.8f)
    val options = listOf(opacity, blur, refraction, border, saturation, dim)

    private var enabledState by mutableStateOf<Boolean?>(null)
    var enabled: Boolean
        get() = enabledState ?: prefs.getBoolean("enabled", true)
        set(new) {
            enabledState = new
            prefs.edit().putBoolean("enabled", new).apply()
        }

    /** True while a finger is on a slider, so that the pages underneath stay put. */
    var sliding by mutableStateOf(false)

    fun reset() {
        enabled = true
        options.forEach { it.value = it.default }
    }
}
