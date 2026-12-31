package com.github.libretube

import com.github.libretube.ui.models.ContentLoadState
import com.github.libretube.ui.models.LoadFailureKind
import com.github.libretube.ui.models.loadContent
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.fail
import org.junit.Test

class ContentLoadStateTest {
    @Test
    fun returnsContentAndEmptySeparately() = runBlocking {
        assertEquals(
            ContentLoadState.Content(listOf("video")),
            loadContent(1000, { listOf("video") }, List<String>::isEmpty)
        )
        assertEquals(
            ContentLoadState.Empty,
            loadContent(1000, { emptyList<String>() }, List<String>::isEmpty)
        )
    }

    @Test
    fun reportsTimeoutAndNetworkError() = runBlocking {
        assertEquals(
            ContentLoadState.Error(LoadFailureKind.TIMEOUT),
            loadContent(1, { kotlinx.coroutines.delay(100); "late" })
        )
        assertEquals(
            ContentLoadState.Error(LoadFailureKind.NETWORK),
            loadContent<String>(1000, { throw IOException("offline") })
        )
    }

    @Test
    fun propagatesCallerCancellation() {
        try {
            runBlocking {
                loadContent<String>(1000, { throw CancellationException("cancelled") })
            }
            fail("Caller cancellation should be rethrown")
        } catch (_: CancellationException) {
            // Expected: cancellation must not be converted into empty content or a request error.
        }
    }
}
