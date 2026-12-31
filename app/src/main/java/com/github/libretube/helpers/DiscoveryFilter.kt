package com.github.libretube.helpers

import com.github.libretube.constants.PreferenceKeys

/** Discovery-only content preferences. Unknown Shorts metadata stays visible. */
object DiscoveryFilter {
    val hideShorts: Boolean
        get() = PreferenceHelper.getBoolean(PreferenceKeys.HIDE_DISCOVERY_SHORTS, false)

    fun allows(isShort: Boolean?, hideShorts: Boolean): Boolean =
        !hideShorts || isShort != true
}
