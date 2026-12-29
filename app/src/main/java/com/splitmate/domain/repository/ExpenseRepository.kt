package com.splitmate.domain.repository

import com.splitmate.domain.model.Money
import com.splitmate.domain.model.Expense
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {
    fun getExpenses(): Flow<List<Expense>>
    suspend fun getExpenseById(id: Long): Expense?
    suspend fun saveExpense(expense: Expense): Long
    suspend fun deleteExpense(expense: Expense)
    fun getTotalAmount(): Flow<Money>
}
