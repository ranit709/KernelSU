package me.weishu.kernelsu.ui.component.miuix

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.weishu.kernelsu.R
import me.weishu.kernelsu.ui.component.material.GlassConfig
import top.yukonga.miuix.kmp.basic.Slider
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.preference.SwitchPreference
import java.util.Locale

@Composable
fun GlassSettingsMiuix() {
    Card(modifier = Modifier.padding(top = 12.dp).fillMaxWidth()) {
        SwitchPreference(
            title = stringResource(R.string.glass_title),
            summary = stringResource(R.string.glass_summary),
            checked = GlassConfig.enabled,
            onCheckedChange = { GlassConfig.enabled = it },
        )
        GlassConfig.options.forEach { option ->
            Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text(stringResource(option.label) + "  " + String.format(Locale.US, "%.2f", option.value))
                Slider(
                    value = option.value,
                    onValueChange = { option.value = it },
                    valueRange = option.range,
                    modifier = Modifier.padding(top = 6.dp),
                )
            }
        }
        TextButton(
            text = stringResource(R.string.glass_reset),
            onClick = { GlassConfig.reset() },
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
        )
    }
}
