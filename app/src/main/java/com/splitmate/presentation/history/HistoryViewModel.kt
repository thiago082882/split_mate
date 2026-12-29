package com.splitmate.presentation.history

import kotlinx.coroutines.flow.catch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.splitmate.application.usecase.GetExpensesUseCase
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
class HistoryViewModel @Inject constructor(
    private val getExpenses: GetExpensesUseCase
) : ViewModel() {

    private val _state  = MutableStateFlow(HistoryContract.State())
    val state: StateFlow<HistoryContract.State> = _state.asStateFlow()

    private val _effect = Channel<HistoryContract.Effect>(Channel.BUFFERED)
    val effect: Flow<HistoryContract.Effect> = _effect.receiveAsFlow()

    init {
        observeExpenses()
    }

    fun onIntent(intent: HistoryContract.Intent) {
        when (intent) {
            HistoryContract.Intent.OnBack              ->
                setEffect { HistoryContract.Effect.NavigateBack }
            is HistoryContract.Intent.OnExpenseClicked ->
                setEffect { HistoryContract.Effect.NavigateToDetail(intent.id) }
        }
    }

    private fun observeExpenses() {
        viewModelScope.launch {
            getExpenses()
                .catch { _state.update { it.copy(isLoading = false, hasError = true) } }
                .collect { list ->
                _state.update { it.copy(expenses = list, isLoading = false) }
            }
        }
    }

    private fun setEffect(builder: () -> HistoryContract.Effect) =
        viewModelScope.launch { _effect.send(builder()) }
}
