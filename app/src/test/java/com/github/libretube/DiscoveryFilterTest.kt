package com.github.libretube

import com.github.libretube.helpers.DiscoveryFilter
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DiscoveryFilterTest {
    @Test
    fun defaultKeepsAllContent() {
        assertTrue(DiscoveryFilter.allows(true, false))
        assertTrue(DiscoveryFilter.allows(false, false))
        assertTrue(DiscoveryFilter.allows(null, false))
    }

    @Test
    fun enabledHidesOnlyConfirmedShorts() {
        assertFalse(DiscoveryFilter.allows(true, true))
        assertTrue(DiscoveryFilter.allows(false, true))
        assertTrue(DiscoveryFilter.allows(null, true))
    }
}
