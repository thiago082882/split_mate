package com.splitmate.presentation.home

import com.splitmate.domain.model.Money
import com.splitmate.domain.model.Expense

object HomeContract {

    enum class TimeOfDay { MORNING, AFTERNOON, EVENING }

    data class State(
        val userName:       String        = "",
        val timeOfDay:      TimeOfDay     = TimeOfDay.EVENING,
        val totalAmount:    Money         = Money.ZERO,
        val recentExpenses: List<Expense> = emptyList(),
        val expenseCount: Int = 0,
        val unreadCount:    Int           = 0,
        val isLoading:      Boolean       = true,
        val hasError: Boolean = false
    )

    sealed class Intent {
        data object OnScannerClicked                        : Intent()
        data object OnHistoryClicked                        : Intent()
        data object OnNotificationsClicked                  : Intent()
        data class  OnExpenseClicked(val expenseId: Long)   : Intent()
    }

    sealed class Effect {
        data object NavigateToScanner                       : Effect()
        data object NavigateToHistory                       : Effect()
        data object NavigateToNotifications                 : Effect()
        data class  NavigateToDetail(val expenseId: Long)  : Effect()
    }
}
