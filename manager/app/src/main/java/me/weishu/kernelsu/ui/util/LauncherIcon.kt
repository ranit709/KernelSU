package me.weishu.kernelsu.ui.util

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

/** Switches the home screen icon by enabling exactly one of the two launcher aliases. */
object LauncherIcon {
    private const val DEFAULT = "me.weishu.kernelsu.ui.LauncherDefault"
    private const val BUBBLE = "me.weishu.kernelsu.ui.LauncherBubble"

    fun isBubble(context: Context): Boolean =
        context.packageManager.getComponentEnabledSetting(ComponentName(context, BUBBLE)) ==
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED

    fun setBubble(context: Context, enabled: Boolean) {
        val (on, off) = if (enabled) BUBBLE to DEFAULT else DEFAULT to BUBBLE
        // Enable the new alias first so the app never has zero launcher entries.
        listOf(
            on to PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            off to PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
        ).forEach { (name, state) ->
            context.packageManager.setComponentEnabledSetting(
                ComponentName(context, name), state, PackageManager.DONT_KILL_APP
            )
        }
    }
}
