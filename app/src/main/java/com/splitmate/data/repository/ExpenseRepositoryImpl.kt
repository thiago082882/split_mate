package com.splitmate.data.repository

import com.splitmate.domain.model.Money
import com.splitmate.data.local.dao.ExpenseDao
import com.splitmate.data.local.entity.toDomain
import com.splitmate.data.local.entity.toEntity
import com.splitmate.domain.model.Expense
import com.splitmate.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExpenseRepositoryImpl @Inject constructor(
    private val dao: ExpenseDao
) : ExpenseRepository {

    override fun getExpenses(): Flow<List<Expense>> =
        dao.getAllExpenses().map { list -> list.map { it.toDomain() } }

    override suspend fun getExpenseById(id: Long): Expense? =
        dao.getExpenseById(id)?.toDomain()

    override suspend fun saveExpense(expense: Expense): Long =
        dao.insertExpense(expense.toEntity())

    override suspend fun deleteExpense(expense: Expense) =
        dao.deleteExpense(expense.toEntity())

    override fun getTotalAmount(): Flow<Money> =
        dao.getTotalAmount().map { Money(it) }
}
