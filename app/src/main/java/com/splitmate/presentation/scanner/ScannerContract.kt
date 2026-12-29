package com.splitmate.presentation.scanner

import com.splitmate.domain.model.Money
import com.splitmate.domain.model.ExpenseCategory

object ScannerContract {

    enum class ErrorCode { INVALID_VALUE, INVALID_TOTAL, SAVE_FAILED }

    data class State(
        val isScanning:        Boolean         = true,
        val detectedValue:     Money?          = null,
        val isSheetVisible:    Boolean         = false,
        val category:          ExpenseCategory = ExpenseCategory.FOOD,
        val people:            Int             = 2,
        val discount:          Int             = 0,
        val tax:               Int             = 0,
        val expenseName:       String          = "",
        val manualValueText:   String          = "",
        val isManualInputMode: Boolean         = false,
        val isSaving:          Boolean         = false
    ) {
        val adjustedTotal: Money
            get() = (detectedValue ?: Money.ZERO).adjustedBy(tax, discount)

        val calculatedPerPerson: Money
            get() = adjustedTotal.largestShare(people)
    }

    sealed class Intent {
        data class  OnValueDetected(val value: Money)           : Intent()
        data object OnManualInputToggle                          : Intent()
        data class  OnManualValueChanged(val text: String)       : Intent()
        data object OnManualValueConfirmed                       : Intent()
        data object OnDismissSheet                               : Intent()
        data class  OnCategorySelected(val cat: ExpenseCategory) : Intent()
        data object OnIncreasePeople                             : Intent()
        data object OnDecreasePeople                             : Intent()
        data class  OnDiscountChanged(val pct: Int)              : Intent()
        data class  OnTaxChanged(val pct: Int)                   : Intent()
        data class  OnExpenseNameChanged(val name: String)       : Intent()
        data object OnSplitConfirmed                             : Intent()
        data object OnBack                                       : Intent()
    }

    sealed class Effect {
        data object NavigateToHome                  : Effect()
        data object NavigateBack                    : Effect()
        data class  ShowError(val code: ErrorCode)  : Effect()
    }
}
