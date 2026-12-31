package com.github.libretube.ui.models

import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout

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
    val value = withTimeout(timeoutMillis) { request() }
    if (isEmpty(value)) ContentLoadState.Empty else ContentLoadState.Content(value)
} catch (error: TimeoutCancellationException) {
    ContentLoadState.Error(LoadFailureKind.TIMEOUT)
} catch (cancelled: CancellationException) {
    throw cancelled
} catch (error: Exception) {
    onError(error)
    ContentLoadState.Error(
        if (error is IOException) LoadFailureKind.NETWORK else LoadFailureKind.UNKNOWN
    )
}
