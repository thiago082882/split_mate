package com.splitmate.presentation.home

import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.catch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.splitmate.application.usecase.GetExpensesUseCase
import com.splitmate.application.usecase.GetTotalAmountUseCase
import com.splitmate.application.usecase.GetUnreadCountUseCase
import com.splitmate.application.usecase.GetUserNameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getExpenses:    GetExpensesUseCase,
    private val getTotalAmount: GetTotalAmountUseCase,
    private val getUserName:    GetUserNameUseCase,
    private val getUnreadCount: GetUnreadCountUseCase
) : ViewModel() {

    private val _state  = MutableStateFlow(HomeContract.State())
    val state: StateFlow<HomeContract.State> = _state.asStateFlow()

    private val _effect = Channel<HomeContract.Effect>(Channel.BUFFERED)
    val effect: Flow<HomeContract.Effect> = _effect.receiveAsFlow()

    init { observeData() }

    fun onIntent(intent: HomeContract.Intent) {
        when (intent) {
            HomeContract.Intent.OnScannerClicked ->
                setEffect { HomeContract.Effect.NavigateToScanner }
            HomeContract.Intent.OnHistoryClicked ->
                setEffect { HomeContract.Effect.NavigateToHistory }
            HomeContract.Intent.OnNotificationsClicked ->
                setEffect { HomeContract.Effect.NavigateToNotifications }
            is HomeContract.Intent.OnExpenseClicked ->
                setEffect { HomeContract.Effect.NavigateToDetail(intent.expenseId) }
        }
    }

    private fun observeData() {
        viewModelScope.launch {
            combine(
                getUserName(),
                getTotalAmount(),
                getExpenses(),
                getUnreadCount()
            ) { name, total, expenses, unread ->
                HomeContract.State(
                    userName       = name,
                    timeOfDay      = currentTimeOfDay(),
                    totalAmount    = total,
                    recentExpenses = expenses.take(4),
                    expenseCount   = expenses.size,
                    unreadCount    = unread,
                    isLoading      = false
                )
            }
                .catch { _state.update { it.copy(isLoading = false, hasError = true) } }
                .collect { _state.value = it }
        }
    }

    private fun currentTimeOfDay(): HomeContract.TimeOfDay {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 5..11 -> HomeContract.TimeOfDay.MORNING
            in 12..17 -> HomeContract.TimeOfDay.AFTERNOON
            else -> HomeContract.TimeOfDay.EVENING
        }
    }

    private fun setEffect(builder: () -> HomeContract.Effect) =
        viewModelScope.launch { _effect.send(builder()) }
}
