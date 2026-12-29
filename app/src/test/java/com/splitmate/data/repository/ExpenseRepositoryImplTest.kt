package com.splitmate.data.repository

import com.splitmate.domain.model.Money
import app.cash.turbine.test
import com.splitmate.data.local.dao.ExpenseDao
import com.splitmate.data.local.entity.toEntity
import com.splitmate.domain.model.ExpenseCategory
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

class ExpenseRepositoryImplTest {

    private lateinit var dao: ExpenseDao
    private lateinit var repository: ExpenseRepositoryImpl

    @Before
    fun setUp() {
        dao        = mockk(relaxed = true)
        repository = ExpenseRepositoryImpl(dao)
    }

    // ── getExpenses ────────────────────────────────────────────────────────────

    @Test
    fun `getExpenses emits mapped domain list`() = runTest {
        val entity1 = TestFixtures.expenseEntity(id = 1L, name = "Jantar")
        val entity2 = TestFixtures.expenseEntity(id = 2L, name = "Almoço", category = ExpenseCategory.BAR.name)
        every { dao.getAllExpenses() } returns flowOf(listOf(entity1, entity2))

        repository.getExpenses().test {
            val list = awaitItem()
            assertEquals(2, list.size)
            assertEquals(1L, list[0].id)
            assertEquals("Jantar", list[0].name)
            assertEquals(ExpenseCategory.FOOD, list[0].category)
            assertEquals(2L, list[1].id)
            assertEquals(ExpenseCategory.BAR, list[1].category)
            awaitComplete()
        }
    }

    @Test
    fun `getExpenses emits empty list when dao has no data`() = runTest {
        every { dao.getAllExpenses() } returns flowOf(emptyList())

        repository.getExpenses().test {
            assertEquals(emptyList<Any>(), awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `getExpenses emits multiple updates from dao flow`() = runTest {
        val first  = listOf(TestFixtures.expenseEntity(id = 1L))
        val second = listOf(TestFixtures.expenseEntity(id = 1L), TestFixtures.expenseEntity(id = 2L))
        every { dao.getAllExpenses() } returns kotlinx.coroutines.flow.flow {
            emit(first)
            emit(second)
        }

        repository.getExpenses().test {
            assertEquals(1, awaitItem().size)
            assertEquals(2, awaitItem().size)
            awaitComplete()
        }
    }

    // ── getExpenseById ─────────────────────────────────────────────────────────

    @Test
    fun `getExpenseById returns mapped expense when found`() = runTest {
        val entity = TestFixtures.expenseEntity(id = 5L, name = "Cinema")
        coEvery { dao.getExpenseById(5L) } returns entity

        val result = repository.getExpenseById(5L)

        assertEquals(5L, result?.id)
        assertEquals("Cinema", result?.name)
    }

    @Test
    fun `getExpenseById returns null when not found`() = runTest {
        coEvery { dao.getExpenseById(99L) } returns null

        assertNull(repository.getExpenseById(99L))
    }

    // ── saveExpense ────────────────────────────────────────────────────────────

    @Test
    fun `saveExpense delegates to dao and returns generated id`() = runTest {
        val expense = TestFixtures.expense(id = 0L)
        coEvery { dao.insertExpense(any()) } returns 42L

        val result = repository.saveExpense(expense)

        assertEquals(42L, result)
        coVerify(exactly = 1) { dao.insertExpense(expense.toEntity()) }
    }

    @Test
    fun `saveExpense passes correct entity to dao`() = runTest {
        val expense = TestFixtures.expense(
            name            = "Churrasco",
            totalAmount     = Money(30_000),
            perPersonAmount = Money(7_500),
            people          = 4,
            category        = ExpenseCategory.FOOD
        )
        coEvery { dao.insertExpense(any()) } returns 1L

        repository.saveExpense(expense)

        coVerify {
            dao.insertExpense(
                match { entity ->
                    entity.name            == "Churrasco" &&
                    entity.totalAmountCents     == 30_000L &&
                    entity.perPersonAmountCents == 7_500L &&
                    entity.people          == 4 &&
                    entity.category        == ExpenseCategory.FOOD.name
                }
            )
        }
    }

    // ── deleteExpense ──────────────────────────────────────────────────────────

    @Test
    fun `deleteExpense calls dao with mapped entity`() = runTest {
        val expense = TestFixtures.expense(id = 3L)

        repository.deleteExpense(expense)

        coVerify(exactly = 1) { dao.deleteExpense(expense.toEntity()) }
    }

    // ── getTotalAmount ─────────────────────────────────────────────────────────

    @Test
    fun `getTotalAmount emits value from dao`() = runTest {
        every { dao.getTotalAmount() } returns flowOf(25_000L)

        repository.getTotalAmount().test {
            assertEquals(Money(25_000), awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `getTotalAmount emits zero when no expenses`() = runTest {
        every { dao.getTotalAmount() } returns flowOf(0L)

        repository.getTotalAmount().test {
            assertEquals(Money(0), awaitItem())
            awaitComplete()
        }
    }
}
