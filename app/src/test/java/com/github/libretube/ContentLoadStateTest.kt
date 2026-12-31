package com.github.libretube

import com.github.libretube.ui.models.ContentLoadState
import com.github.libretube.ui.models.LoadFailureKind
import com.github.libretube.ui.models.loadContent
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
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
            loadContent<String>(25, { awaitCancellation() })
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
            // Cancellation must not become empty content or an error message.
        }
    }

    @Test
    fun parentTimeoutCannotPublishARequestError() {
        var resultPublished = false
        var errorLogged = false
        try {
            runBlocking {
                withTimeout(50) {
                    loadContent<String>(
                        5000,
                        { awaitCancellation() },
                        onError = { errorLogged = true }
                    )
                    resultPublished = true
                }
            }
            fail("Parent timeout should cancel the request")
        } catch (_: TimeoutCancellationException) {
            assertFalse(resultPublished)
            assertFalse(errorLogged)
        }
    }

    @Test
    fun nullablePayloadIsNotMistakenForATimeout() = runBlocking {
        assertEquals(
            ContentLoadState.Content<String?>(null),
            loadContent<String?>(1000, { null })
        )
    }

    @Test
    fun parsingFailureIsReportedAndNotTurnedIntoEmptyContent() = runBlocking {
        val failure = IllegalStateException("invalid response")
        var logged: Exception? = null
        val result = loadContent<String>(
            1000, { throw failure }, onError = { logged = it }
        )
        assertEquals(ContentLoadState.Error(LoadFailureKind.UNKNOWN), result)
        assertSame(failure, logged)
    }
}
