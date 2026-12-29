package com.splitmate.presentation.util

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/** Como `launch`, mas entrega falhas a [onError] em vez de derrubar o app. Cancelamento é preservado. */
fun CoroutineScope.launchSafely(
    onError: suspend (Exception) -> Unit,
    block: suspend CoroutineScope.() -> Unit
): Job = launch {
    try {
        block()
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        onError(e)
    }
}
