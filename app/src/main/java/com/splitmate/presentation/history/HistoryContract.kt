package com.splitmate.presentation.history

import com.splitmate.domain.model.Expense

object HistoryContract {

    data class State(
        val expenses:  List<Expense> = emptyList(),
        val isLoading: Boolean       = true,
        val hasError: Boolean = false
    )

    sealed class Intent {
        data object OnBack                           : Intent()
        data class  OnExpenseClicked(val id: Long)  : Intent()
    }

    sealed class Effect {
        data object NavigateBack                     : Effect()
        data class  NavigateToDetail(val id: Long)  : Effect()
    }
}
