package me.weishu.kernelsu.ui.component.material

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.weishu.kernelsu.R
import java.util.Locale

@Composable
fun GlassSettingsMaterial(modifier: Modifier = Modifier) {
    TonalCard(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(stringResource(R.string.glass_title))
                Switch(checked = GlassConfig.enabled, onCheckedChange = { GlassConfig.enabled = it })
            }
            GlassConfig.options.forEach { option ->
                Text(stringResource(option.label) + "  " + String.format(Locale.US, "%.2f", option.value))
                Slider(value = option.value, onValueChange = { option.value = it }, valueRange = option.range, modifier = Modifier.holdPages())
            }
            TextButton(onClick = { GlassConfig.reset() }) { Text(stringResource(R.string.glass_reset)) }
        }
    }
}
