package com.github.libretube.helpers

import com.github.libretube.constants.PreferenceKeys

/**
 * Discovery-only content preferences. Never change history, playlists or the
 * ability to open a specific video. Unknown short metadata stays visible.
 */
object DiscoveryFilter {
    val hideShorts: Boolean
        get() = PreferenceHelper.getBoolean(PreferenceKeys.HIDE_DISCOVERY_SHORTS, false)

    fun allows(isShort: Boolean?, hideShorts: Boolean): Boolean =
        !hideShorts || isShort != true
}
