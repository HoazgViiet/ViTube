package com.github.libretube.ui.fragments

import com.github.libretube.api.TrendingCategory

/** A separate destination: Live must not change the Music tab's saved category. */
class LiveDiscoveryFragment : TrendsFragment() {
    override val discoveryCategory = TrendingCategory.LIVE
}
