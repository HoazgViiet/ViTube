package com.github.libretube

import com.github.libretube.helpers.DiscoveryFilter
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DiscoveryFilterTest {
    @Test
    fun keepsAllResultsWhenDisabled() {
        assertTrue(DiscoveryFilter.allows(true, hideShorts = false))
        assertTrue(DiscoveryFilter.allows(false, hideShorts = false))
        assertTrue(DiscoveryFilter.allows(null, hideShorts = false))
    }

    @Test
    fun hidesOnlyRecognizedShortsWhenEnabled() {
        assertFalse(DiscoveryFilter.allows(true, hideShorts = true))
        assertTrue(DiscoveryFilter.allows(false, hideShorts = true))
        assertTrue(DiscoveryFilter.allows(null, hideShorts = true))
    }
}
