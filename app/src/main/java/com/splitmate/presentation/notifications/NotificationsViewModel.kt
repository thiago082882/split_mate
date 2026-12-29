package com.splitmate.presentation.notifications

import com.splitmate.presentation.util.launchSafely
import kotlinx.coroutines.flow.catch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.splitmate.application.usecase.ClearAllNotificationsUseCase
import com.splitmate.application.usecase.DeleteNotificationUseCase
import com.splitmate.application.usecase.GetNotificationsUseCase
import com.splitmate.application.usecase.MarkAllNotificationsReadUseCase
import com.splitmate.application.usecase.MarkNotificationReadUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotificationsViewModel @Inject constructor(
    private val getNotifications:   GetNotificationsUseCase,
    private val markRead:           MarkNotificationReadUseCase,
    private val markAllRead:        MarkAllNotificationsReadUseCase,
    private val deleteNotification: DeleteNotificationUseCase,
    private val clearAll:           ClearAllNotificationsUseCase
) : ViewModel() {

    private val _state  = MutableStateFlow(NotificationsContract.State())
    val state: StateFlow<NotificationsContract.State> = _state.asStateFlow()

    private val _effect = Channel<NotificationsContract.Effect>(Channel.BUFFERED)
    val effect: Flow<NotificationsContract.Effect> = _effect.receiveAsFlow()

    init {
        observeNotifications()
    }

    fun onIntent(intent: NotificationsContract.Intent) {
        when (intent) {
            NotificationsContract.Intent.OnBack ->
                setEffect { NotificationsContract.Effect.NavigateBack }

            NotificationsContract.Intent.OnMarkAllRead ->
                markAllNotificationsRead()

            NotificationsContract.Intent.OnClearAll ->
                clearAllNotifications()

            is NotificationsContract.Intent.OnNotificationClicked ->
                onNotificationClicked(id = intent.id, expenseId = intent.expenseId)

            is NotificationsContract.Intent.OnPayClicked ->
                setEffect { NotificationsContract.Effect.NavigateToDetail(intent.expenseId) }

            is NotificationsContract.Intent.OnDeleteNotification ->
                removeNotification(id = intent.id)
        }
    }

    private fun observeNotifications() {
        viewModelScope.launch {
            getNotifications()
                .catch { _state.update { it.copy(isLoading = false, hasError = true) } }
                .collect { list ->
                _state.update { it.copy(notifications = list, isLoading = false) }
            }
        }
    }

    private fun markAllNotificationsRead() {
        write { markAllRead() }
    }

    private fun clearAllNotifications() {
        write { clearAll() }
    }

    private fun onNotificationClicked(id: Long, expenseId: Long) {
        write { markRead(id) }
        setEffect { NotificationsContract.Effect.NavigateToDetail(expenseId) }
    }

    private fun removeNotification(id: Long) {
        write { deleteNotification(id) }
    }

    private fun write(block: suspend () -> Unit) {
        viewModelScope.launchSafely(
            onError = { _effect.send(NotificationsContract.Effect.ShowActionError) }
        ) { block() }
    }

    private fun setEffect(builder: () -> NotificationsContract.Effect) =
        viewModelScope.launch { _effect.send(builder()) }
}
