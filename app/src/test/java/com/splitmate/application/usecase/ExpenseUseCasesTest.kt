package com.splitmate.application.usecase

import com.splitmate.domain.model.Money
import app.cash.turbine.test
import com.splitmate.domain.repository.ExpenseRepository
import com.splitmate.domain.repository.UserRepository
import com.splitmate.util.TestFixtures
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class ExpenseUseCasesTest {

    private lateinit var expenseRepo: ExpenseRepository
    private lateinit var userRepo: UserRepository

    @Before
    fun setUp() {
        expenseRepo = mockk(relaxed = true)
        userRepo    = mockk(relaxed = true)
    }

    // ── GetExpensesUseCase ─────────────────────────────────────────────────────

    @Test
    fun `GetExpensesUseCase invokes repository and emits list`() = runTest {
        val list = listOf(TestFixtures.expense(id = 1L), TestFixtures.expense(id = 2L))
        every { expenseRepo.getExpenses() } returns flowOf(list)

        GetExpensesUseCase(expenseRepo)().test {
            val result = awaitItem()
            assertEquals(2, result.size)
            awaitComplete()
        }
    }

    @Test
    fun `GetExpensesUseCase emits empty list`() = runTest {
        every { expenseRepo.getExpenses() } returns flowOf(emptyList())

        GetExpensesUseCase(expenseRepo)().test {
            assertEquals(0, awaitItem().size)
            awaitComplete()
        }
    }

    // ── SaveExpenseUseCase ─────────────────────────────────────────────────────

    @Test
    fun `SaveExpenseUseCase delegates to repository and returns id`() = runTest {
        val expense = TestFixtures.expense()
        coEvery { expenseRepo.saveExpense(expense) } returns 99L

        val result = SaveExpenseUseCase(expenseRepo)(expense)

        assertEquals(99L, result)
        coVerify(exactly = 1) { expenseRepo.saveExpense(expense) }
    }

    // ── DeleteExpenseUseCase ───────────────────────────────────────────────────

    @Test
    fun `DeleteExpenseUseCase delegates to repository`() = runTest {
        val expense = TestFixtures.expense(id = 3L)

        DeleteExpenseUseCase(expenseRepo)(expense)

        coVerify(exactly = 1) { expenseRepo.deleteExpense(expense) }
    }

    // ── GetTotalAmountUseCase ──────────────────────────────────────────────────

    @Test
    fun `GetTotalAmountUseCase emits total from repository`() = runTest {
        every { expenseRepo.getTotalAmount() } returns flowOf(Money(35_000))

        GetTotalAmountUseCase(expenseRepo)().test {
            assertEquals(Money(35_000), awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `GetTotalAmountUseCase emits zero when empty`() = runTest {
        every { expenseRepo.getTotalAmount() } returns flowOf(Money(0))

        GetTotalAmountUseCase(expenseRepo)().test {
            assertEquals(Money(0), awaitItem())
            awaitComplete()
        }
    }

    // ── GetExpenseByIdUseCase ──────────────────────────────────────────────────

    @Test
    fun `GetExpenseByIdUseCase returns expense when found`() = runTest {
        val expense = TestFixtures.expense(id = 5L, name = "Show")
        coEvery { expenseRepo.getExpenseById(5L) } returns expense

        val result = GetExpenseByIdUseCase(expenseRepo)(5L)

        assertEquals(5L, result?.id)
        assertEquals("Show", result?.name)
    }

    @Test
    fun `GetExpenseByIdUseCase returns null when not found`() = runTest {
        coEvery { expenseRepo.getExpenseById(99L) } returns null

        assertNull(GetExpenseByIdUseCase(expenseRepo)(99L))
    }

    // ── GetUserNameUseCase ─────────────────────────────────────────────────────

    @Test
    fun `GetUserNameUseCase emits name from repository`() = runTest {
        every { userRepo.userName } returns flowOf("Lucas")

        GetUserNameUseCase(userRepo)().test {
            assertEquals("Lucas", awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `GetUserNameUseCase emits empty string when not set`() = runTest {
        every { userRepo.userName } returns flowOf("")

        GetUserNameUseCase(userRepo)().test {
            assertEquals("", awaitItem())
            awaitComplete()
        }
    }

    // ── SaveUserNameUseCase ────────────────────────────────────────────────────

    @Test
    fun `SaveUserNameUseCase delegates to repository`() = runTest {
        SaveUserNameUseCase(userRepo)("Carlos")
        coVerify(exactly = 1) { userRepo.saveUserName("Carlos") }
    }
}
