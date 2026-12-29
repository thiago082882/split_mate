package com.splitmate.application.usecase

import com.splitmate.domain.model.Money
import com.splitmate.domain.model.Expense
import com.splitmate.domain.repository.ExpenseRepository
import com.splitmate.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow

class GetExpensesUseCase(
    private val repository: ExpenseRepository
) {
    operator fun invoke(): Flow<List<Expense>> = repository.getExpenses()
}

class SaveExpenseUseCase(
    private val repository: ExpenseRepository
) {
    suspend operator fun invoke(expense: Expense): Long = repository.saveExpense(expense)
}

class DeleteExpenseUseCase(
    private val repository: ExpenseRepository
) {
    suspend operator fun invoke(expense: Expense) = repository.deleteExpense(expense)
}

class GetTotalAmountUseCase(
    private val repository: ExpenseRepository
) {
    operator fun invoke(): Flow<Money> = repository.getTotalAmount()
}

class GetExpenseByIdUseCase(
    private val repository: ExpenseRepository
) {
    suspend operator fun invoke(id: Long): Expense? = repository.getExpenseById(id)
}

class GetUserNameUseCase(
    private val repository: UserRepository
) {
    operator fun invoke(): Flow<String> = repository.userName
}

class SaveUserNameUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(name: String) = repository.saveUserName(name)
}
