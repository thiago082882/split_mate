package com.splitmate.presentation.notifications

import com.splitmate.domain.model.AppNotification

object NotificationsContract {

    data class State(
        val notifications: List<AppNotification> = emptyList(),
        val isLoading:     Boolean                = true,
        val hasError: Boolean = false
    ) {
        val isEmpty: Boolean get() = !isLoading && notifications.isEmpty()
    }

    sealed class Intent {
        data object OnBack                                                    : Intent()
        data object OnMarkAllRead                                             : Intent()
        data object OnClearAll                                                : Intent()
        data class  OnNotificationClicked(val id: Long, val expenseId: Long) : Intent()
        data class  OnPayClicked(val expenseId: Long)                        : Intent()
        data class  OnDeleteNotification(val id: Long)                       : Intent()
    }

    sealed class Effect {

        data object NavigateBack : Effect()
        data object ShowActionError : Effect()
        data class NavigateToDetail(val expenseId: Long) : Effect()

    }
}
