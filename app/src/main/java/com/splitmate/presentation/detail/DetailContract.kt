package com.splitmate.presentation.detail

import com.splitmate.domain.model.Expense

object DetailContract {

    data class State(
        val expense:   Expense? = null,
        val isLoading: Boolean  = true,
        val hasError: Boolean = false
    )

    sealed class Intent {
        data object OnBack   : Intent()
        data object OnShare  : Intent()
        data object OnDelete : Intent()
    }

    sealed class Effect {
        data object NavigateBack                          : Effect()
        data class  ShareExpense(val expense: Expense)   : Effect()
        data object ExpenseDeleted                        : Effect()
        data object ShowActionError                       : Effect()
    }
}
