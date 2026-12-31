package com.github.libretube.extensions

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.withContext

suspend fun <T> runSafely(
    onSuccess: (List<T>) -> Unit = { },
    ioBlock: suspend () -> List<T>
) {
    withContext(Dispatchers.IO) {
        val result = try {
            ioBlock.invoke()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            return@withContext
        }.takeIf { it.isNotEmpty() } ?: return@withContext

        withContext(Dispatchers.Main) {
            if (result.isNotEmpty()) {
                onSuccess.invoke(result)
            }
        }
    }
}
