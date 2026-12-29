package com.splitmate.presentation.scanner

import com.splitmate.presentation.util.launchSafely
import com.splitmate.domain.model.Money
import com.splitmate.presentation.util.label
import com.splitmate.presentation.util.emoji
import com.splitmate.core.camera.ReceiptAnalyzer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.splitmate.core.camera.ReceiptScanner
import com.splitmate.core.notifications.NotificationHelper
import com.splitmate.core.provider.StringProvider
import com.splitmate.domain.model.AppNotification
import com.splitmate.domain.model.Expense
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.application.usecase.SaveSplitUseCase
import com.splitmate.navigation.Screen
import com.splitmate.presentation.util.toBRL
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
class ScannerViewModel @Inject constructor(
    private val saveSplit:          SaveSplitUseCase,
    private val notificationHelper: NotificationHelper,
    private val strings:            StringProvider,
    receiptScanner:                 ReceiptScanner
) : ViewModel() {

    private val _state  = MutableStateFlow(ScannerContract.State())
    val state: StateFlow<ScannerContract.State> = _state.asStateFlow()

    private val _effect = Channel<ScannerContract.Effect>(Channel.BUFFERED)
    val effect: Flow<ScannerContract.Effect> = _effect.receiveAsFlow()

    /** Pronto para a UI plugar no CameraX; a Presentation não conhece ML Kit nem CameraX aqui. */
    val receiptAnalyzer: ReceiptAnalyzer = receiptScanner.analyzer(::onValueDetected)

    fun onIntent(intent: ScannerContract.Intent) {
        when (intent) {
            is ScannerContract.Intent.OnValueDetected      -> onValueDetected(intent.value)
            ScannerContract.Intent.OnManualInputToggle     -> toggleManualInput()
            is ScannerContract.Intent.OnManualValueChanged -> setState { copy(manualValueText = intent.text) }
            ScannerContract.Intent.OnManualValueConfirmed  -> confirmManualValue()
            ScannerContract.Intent.OnDismissSheet          -> dismissSheet()
            is ScannerContract.Intent.OnCategorySelected   -> setState { copy(category = intent.cat) }
            ScannerContract.Intent.OnIncreasePeople        -> setState { copy(people = (people + 1).coerceAtMost(MAX_PEOPLE)) }
            ScannerContract.Intent.OnDecreasePeople        -> setState { copy(people = (people - 1).coerceAtLeast(MIN_PEOPLE)) }
            is ScannerContract.Intent.OnDiscountChanged    -> setState { copy(discount = intent.pct) }
            is ScannerContract.Intent.OnTaxChanged         -> setState { copy(tax = intent.pct) }
            is ScannerContract.Intent.OnExpenseNameChanged -> setState { copy(expenseName = intent.name) }
            ScannerContract.Intent.OnSplitConfirmed        -> confirmSplit()
            ScannerContract.Intent.OnBack                  -> emitEffect(ScannerContract.Effect.NavigateBack)
        }
    }

    private fun onValueDetected(value: Money) {
        if (_state.value.isSheetVisible) return
        setState {
            copy(
                detectedValue  = value,
                isScanning     = false,
                isSheetVisible = true,
                people         = DEFAULT_PEOPLE,
                discount       = 0,
                tax            = 0,
                category       = ExpenseCategory.FOOD,
                expenseName    = ""
            )
        }
    }

    private fun dismissSheet() {
        setState { ScannerContract.State() }
        receiptAnalyzer.reset()
    }

    override fun onCleared() {
        receiptAnalyzer.close()
    }

    private fun toggleManualInput() =
        setState { copy(isManualInputMode = !isManualInputMode, manualValueText = "") }

    private fun confirmManualValue() {
        val value = _state.value.manualValueText
            .replace(",", ".")
            .filter { it.isDigit() || it == '.' }
            .let { Money.parse(it) }

        if (value == null || value <= Money.ZERO) {
            emitEffect(ScannerContract.Effect.ShowError(ScannerContract.ErrorCode.INVALID_VALUE))
            return
        }
        onValueDetected(value)
        setState { copy(isManualInputMode = false, manualValueText = "") }
    }

    @Suppress("MissingPermission")
    private fun confirmSplit() {
        val s = _state.value
        if (s.isSaving) return
        if (s.adjustedTotal <= Money.ZERO) {
            emitEffect(ScannerContract.Effect.ShowError(ScannerContract.ErrorCode.INVALID_TOTAL))
            return
        }
        setState { copy(isSaving = true) }
        viewModelScope.launchSafely(
            onError = {
                setState { copy(isSaving = false) }
                _effect.send(ScannerContract.Effect.ShowError(ScannerContract.ErrorCode.SAVE_FAILED))
            }
        ) {
            val expense = Expense(
                name            = s.expenseName.trim(),
                category        = s.category,
                totalAmount     = s.adjustedTotal,
                perPersonAmount = s.calculatedPerPerson,
                people          = s.people,
                discount        = s.discount,
                tax             = s.tax
            )
            val expandedMsg = strings.expandedMessage(
                total     = s.adjustedTotal.toBRL(),
                people    = s.people,
                tax       = s.tax,
                discount  = s.discount,
                perPerson = s.calculatedPerPerson.toBRL()
            )
            val notifTitle = strings.notifTitle(s.category.emoji, s.category.label)
            val expenseId = saveSplit(expense) { id ->
                AppNotification(
                    id            = 0L,
                    expenseId     = id,
                    title         = notifTitle,
                    body          = expandedMsg,
                    categoryLabel = s.category.label,
                    perPerson     = s.calculatedPerPerson,
                    totalAmount   = s.adjustedTotal,
                    people        = s.people
                )
            }
            // `isSaving` segue ligado: a tela vai sair, e um segundo toque não pode gravar de novo.
            _effect.send(ScannerContract.Effect.NavigateToHome)
            showSystemNotification(expenseId, s.category, notifTitle, expandedMsg)
        }
    }

    /** A despesa já está salva: falhar ao avisar não pode ser reportado como falha ao salvar. */
    @Suppress("MissingPermission")
    private fun showSystemNotification(
        expenseId: Long,
        category: ExpenseCategory,
        title: String,
        message: String
    ) {
        try {
            val uri = Screen.Detail.deepLinkUri(expenseId)
            notificationHelper.dispatch(
                emoji       = category.emoji,
                title       = title,
                expandedMsg = message,
                tapUri      = uri,
                actionLabel = strings.notifActionLabel(),
                actionUri   = uri
            )
        } catch (_: Exception) {
        }
    }

    private fun setState(reduce: ScannerContract.State.() -> ScannerContract.State) =
        _state.update { it.reduce() }

    private fun emitEffect(effect: ScannerContract.Effect) =
        viewModelScope.launch { _effect.send(effect) }

    companion object {
        private const val DEFAULT_PEOPLE = 2
        private const val MIN_PEOPLE     = 1
        private const val MAX_PEOPLE     = 99
    }
}
