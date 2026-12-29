package com.splitmate.application.usecase

import com.splitmate.domain.model.AppNotification
import com.splitmate.domain.model.Expense
import com.splitmate.domain.repository.ExpenseRepository
import com.splitmate.domain.repository.NotificationRepository
import com.splitmate.domain.repository.TransactionRunner
import com.splitmate.util.TestFixtures
import org.junit.Assert.assertEquals
import org.junit.Test
import kotlin.coroutines.Continuation
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.startCoroutine

class SaveSplitUseCaseTest {

    private val writes = mutableListOf<String>()
    private var insideTransaction = false

    private val transaction = object : TransactionRunner {
        override suspend fun <T> run(block: suspend () -> T): T {
            insideTransaction = true
            return try { block() } finally { insideTransaction = false }
        }
    }

    private val expenses = object : ExpenseRepository {
        override fun getExpenses() = TODO()
        override suspend fun getExpenseById(id: Long) = TODO()
        override suspend fun deleteExpense(expense: Expense) = TODO()
        override fun getTotalAmount() = TODO()
        override suspend fun saveExpense(expense: Expense): Long {
            writes += "expense:$insideTransaction"
            return 42L
        }
    }

    private val notifications = object : NotificationRepository {
        override fun getAll() = TODO()
        override fun getUnreadCount() = TODO()
        override suspend fun markAsRead(id: Long) = TODO()
        override suspend fun markAllAsRead() = TODO()
        override suspend fun delete(id: Long) = TODO()
        override suspend fun clearAll() = TODO()
        override suspend fun insert(notification: AppNotification): Long {
            writes += "notification ${notification.expenseId}:$insideTransaction"
            return 1L
        }
    }

    @Test
    fun `writes expense and linked notification inside one transaction`() {
        val useCase = SaveSplitUseCase(expenses, notifications, transaction)
        var result: Result<Long>? = null

        suspend { useCase(TestFixtures.expense()) { TestFixtures.notification().copy(expenseId = it) } }
            .startCoroutine(Continuation(EmptyCoroutineContext) { result = it })

        assertEquals(42L, result?.getOrThrow())
        assertEquals(listOf("expense:true", "notification 42:true"), writes)
    }
}
