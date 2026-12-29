package com.splitmate.data.repository

import com.splitmate.domain.model.Money
import androidx.test.ext.junit.runners.AndroidJUnit4
import app.cash.turbine.test
import com.splitmate.data.local.SplitMateDatabase
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.util.AndroidTestFixtures
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ExpenseRepositoryImplInstrumentedTest {

    @get:Rule val hiltRule = HiltAndroidRule(this)

    @Inject lateinit var db:         SplitMateDatabase
    @Inject lateinit var repository: ExpenseRepositoryImpl

    @Before fun setUp() { hiltRule.inject() }
    @After  fun tearDown() { db.close() }

    @Test fun getExpenses_emptyInitially() = runTest {
        repository.getExpenses().test {
            assertTrue(awaitItem().isEmpty()); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun getExpenses_returnsDomainObjects() = runTest {
        repository.saveExpense(AndroidTestFixtures.expense(name = "Rodízio", category = ExpenseCategory.FOOD))
        repository.getExpenses().test {
            val list = awaitItem()
            assertEquals(1, list.size); assertEquals("Rodízio", list[0].name)
            assertEquals(ExpenseCategory.FOOD, list[0].category); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun getExpenses_returnsNewestFirst() = runTest {
        repository.saveExpense(AndroidTestFixtures.expense(name = "Old", timestamp = 1000L))
        repository.saveExpense(AndroidTestFixtures.expense(name = "New", timestamp = 9000L))
        repository.getExpenses().test {
            val list = awaitItem()
            assertEquals("New", list[0].name); assertEquals("Old", list[1].name)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun getExpenseById_returnsCorrectExpense() = runTest {
        val id = repository.saveExpense(AndroidTestFixtures.expense(name = "Sushi"))
        assertEquals("Sushi", repository.getExpenseById(id)?.name)
    }

    @Test fun getExpenseById_returnsNullWhenMissing() = runTest {
        assertNull(repository.getExpenseById(999L))
    }

    @Test fun saveExpense_returnsPositiveId() = runTest {
        assertTrue(repository.saveExpense(AndroidTestFixtures.expense()) > 0L)
    }

    @Test fun saveExpense_persistsAllFields() = runTest {
        val id = repository.saveExpense(AndroidTestFixtures.expense(
            name = "Festa", category = ExpenseCategory.LEISURE,
            totalAmount = Money(50_000), perPersonAmount = Money(10_000), people = 5, discount = 5, tax = 10
        ))
        val r = repository.getExpenseById(id)!!
        assertEquals("Festa", r.name); assertEquals(ExpenseCategory.LEISURE, r.category)
        assertEquals(Money(50_000), r.totalAmount); assertEquals(5, r.people)
    }

    @Test fun deleteExpense_removesFromRepo() = runTest {
        val id = repository.saveExpense(AndroidTestFixtures.expense(name = "Temp"))
        repository.deleteExpense(repository.getExpenseById(id)!!)
        assertNull(repository.getExpenseById(id))
    }

    @Test fun deleteExpense_doesNotTouchOtherRecords() = runTest {
        val id1 = repository.saveExpense(AndroidTestFixtures.expense(name = "Keep"))
        val id2 = repository.saveExpense(AndroidTestFixtures.expense(name = "Remove"))
        repository.deleteExpense(repository.getExpenseById(id2)!!)
        repository.getExpenses().test {
            val list = awaitItem(); assertEquals(1, list.size); assertEquals(id1, list[0].id)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun getTotalAmount_isZeroWhenEmpty() = runTest {
        repository.getTotalAmount().test {
            assertEquals(Money(0), awaitItem()); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun getTotalAmount_sumsExpenseTotals() = runTest {
        repository.saveExpense(AndroidTestFixtures.expense(totalAmount = Money(5_000)))
        repository.saveExpense(AndroidTestFixtures.expense(totalAmount = Money(3_000)))
        repository.saveExpense(AndroidTestFixtures.expense(totalAmount = Money(2_000)))
        repository.getTotalAmount().test {
            assertEquals(Money(10_000), awaitItem()); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun getTotalAmount_reactsToDelete() = runTest {
        repository.saveExpense(AndroidTestFixtures.expense(totalAmount = Money(8_000)))
        val id = repository.saveExpense(AndroidTestFixtures.expense(totalAmount = Money(2_000)))
        repository.getTotalAmount().test {
            assertEquals(Money(10_000), awaitItem())
            repository.deleteExpense(repository.getExpenseById(id)!!)
            assertEquals(Money(8_000), awaitItem()); cancelAndIgnoreRemainingEvents()
        }
    }
}
