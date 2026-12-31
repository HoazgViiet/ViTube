package com.github.libretube.ui.models

import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeoutOrNull

enum class LoadFailureKind { TIMEOUT, NETWORK, UNKNOWN }

sealed interface ContentLoadState<out T> {
    data object Idle : ContentLoadState<Nothing>
    data object Loading : ContentLoadState<Nothing>
    data object Empty : ContentLoadState<Nothing>
    data class Content<T>(val value: T) : ContentLoadState<T>
    data class Error(val kind: LoadFailureKind) : ContentLoadState<Nothing>
}

suspend fun <T> loadContent(
    timeoutMillis: Long,
    request: suspend () -> T,
    isEmpty: (T) -> Boolean = { false },
    onError: (Exception) -> Unit = {}
): ContentLoadState<T> = try {
    // Only this request's deadline becomes an error. A parent timeout must
    // still cancel its children, rather than publishing an obsolete result.
    withTimeoutOrNull<ContentLoadState<T>>(timeoutMillis) {
        val value = request()
        if (isEmpty(value)) ContentLoadState.Empty else ContentLoadState.Content(value)
    } ?: ContentLoadState.Error(LoadFailureKind.TIMEOUT)
} catch (cancelled: CancellationException) {
    throw cancelled
} catch (error: Exception) {
    currentCoroutineContext().ensureActive()
    onError(error)
    ContentLoadState.Error(
        if (error is IOException) LoadFailureKind.NETWORK else LoadFailureKind.UNKNOWN
    )
}
