package com.splitmate.application.usecase

import com.splitmate.domain.model.AppNotification
import com.splitmate.domain.model.Expense
import com.splitmate.domain.repository.ExpenseRepository
import com.splitmate.domain.repository.NotificationRepository
import com.splitmate.domain.repository.TransactionRunner

/** Grava a despesa e a notificação dela na mesma transação. */
class SaveSplitUseCase(
    private val expenses: ExpenseRepository,
    private val notifications: NotificationRepository,
    private val transaction: TransactionRunner
) {
    suspend operator fun invoke(
        expense: Expense,
        notificationFor: (expenseId: Long) -> AppNotification
    ): Long = transaction.run {
        val expenseId = expenses.saveExpense(expense)
        notifications.insert(notificationFor(expenseId))
        expenseId
    }
}
