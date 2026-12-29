package com.splitmate.presentation.detail

import com.splitmate.presentation.util.launchSafely
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.splitmate.application.usecase.DeleteExpenseUseCase
import com.splitmate.application.usecase.GetExpenseByIdUseCase
import com.splitmate.navigation.Screen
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
class DetailViewModel @Inject constructor(
    savedStateHandle:       SavedStateHandle,
    private val getById:    GetExpenseByIdUseCase,
    private val deleteById: DeleteExpenseUseCase
) : ViewModel() {

    private val expenseId: Long = checkNotNull(savedStateHandle[Screen.Detail.ARG_EXPENSE_ID])

    private val _state  = MutableStateFlow(DetailContract.State())
    val state: StateFlow<DetailContract.State> = _state.asStateFlow()

    private val _effect = Channel<DetailContract.Effect>(Channel.BUFFERED)
    val effect: Flow<DetailContract.Effect> = _effect.receiveAsFlow()

    init { loadExpense() }

    fun onIntent(intent: DetailContract.Intent) {
        when (intent) {
            DetailContract.Intent.OnBack   -> setEffect { DetailContract.Effect.NavigateBack }
            DetailContract.Intent.OnShare  -> _state.value.expense?.let { exp ->
                setEffect { DetailContract.Effect.ShareExpense(exp) }
            }
            DetailContract.Intent.OnDelete -> deleteExpense()
        }
    }

    private fun loadExpense() {
        viewModelScope.launchSafely(
            onError = { _state.update { it.copy(isLoading = false, hasError = true) } }
        ) {
            val expense = getById(expenseId)
            _state.update { it.copy(expense = expense, isLoading = false) }
        }
    }

    private fun deleteExpense() {
        viewModelScope.launchSafely(
            onError = { _effect.send(DetailContract.Effect.ShowActionError) }
        ) {
            _state.value.expense?.let { deleteById(it) }
            _effect.send(DetailContract.Effect.ExpenseDeleted)
        }
    }

    private fun setEffect(builder: () -> DetailContract.Effect) =
        viewModelScope.launch { _effect.send(builder()) }
}
