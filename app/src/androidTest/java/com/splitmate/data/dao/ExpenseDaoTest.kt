package com.splitmate.data.dao

import androidx.test.ext.junit.runners.AndroidJUnit4
import app.cash.turbine.test
import com.splitmate.data.local.SplitMateDatabase
import com.splitmate.data.local.dao.ExpenseDao
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.util.AndroidTestFixtures
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ExpenseDaoTest {

    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    @Inject lateinit var db:  SplitMateDatabase
    @Inject lateinit var dao: ExpenseDao

    @Before
    fun setUp() { hiltRule.inject() }

    @After
    fun tearDown() { db.close() }

    // ── getAllExpenses ──────────────────────────────────────────────────────────

    @Test
    fun getAllExpenses_emptyInitially() = runTest {
        dao.getAllExpenses().test {
            assertTrue(awaitItem().isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getAllExpenses_returnsInsertedItems() = runTest {
        dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Jantar"))
        dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Cinema"))

        dao.getAllExpenses().test {
            val list = awaitItem()
            assertEquals(2, list.size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getAllExpenses_orderedByTimestampDesc() = runTest {
        dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Older", timestamp = 1000L))
        dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Newer", timestamp = 9000L))

        dao.getAllExpenses().test {
            val list = awaitItem()
            assertEquals("Newer", list[0].name)
            assertEquals("Older", list[1].name)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getAllExpenses_updatesAfterNewInsert() = runTest {
        dao.getAllExpenses().test {
            assertTrue(awaitItem().isEmpty())
            dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Pizza"))
            assertEquals(1, awaitItem().size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getAllExpenses_updatesAfterDelete() = runTest {
        val entity = AndroidTestFixtures.expenseEntity(name = "Café")
        val id = dao.insertExpense(entity)

        dao.getAllExpenses().test {
            assertEquals(1, awaitItem().size)
            dao.deleteExpense(entity.copy(id = id))
            assertTrue(awaitItem().isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── getExpenseById ─────────────────────────────────────────────────────────

    @Test
    fun getExpenseById_returnsCorrectItem() = runTest {
        val id = dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Show"))
        val result = dao.getExpenseById(id)
        assertNotNull(result)
        assertEquals("Show", result?.name)
    }

    @Test
    fun getExpenseById_returnsNullForMissingId() = runTest {
        assertNull(dao.getExpenseById(999L))
    }

    @Test
    fun getExpenseById_returnsCorrectItemAmongMany() = runTest {
        dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "A"))
        val target = dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "B"))
        dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "C"))

        val result = dao.getExpenseById(target)
        assertEquals("B", result?.name)
    }

    // ── insertExpense ──────────────────────────────────────────────────────────

    @Test
    fun insertExpense_returnsGeneratedId() = runTest {
        val id = dao.insertExpense(AndroidTestFixtures.expenseEntity())
        assertTrue(id > 0L)
    }

    @Test
    fun insertExpense_replacesOnConflict() = runTest {
        val id = dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Original"))
        dao.insertExpense(AndroidTestFixtures.expenseEntity(id = id, name = "Replaced"))

        dao.getAllExpenses().test {
            val list = awaitItem()
            assertEquals(1, list.size)
            assertEquals("Replaced", list[0].name)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun insertExpense_persists_all_fields() = runTest {
        val entity = AndroidTestFixtures.expenseEntity(
            name            = "Churrasco",
            category        = ExpenseCategory.FOOD.name,
            totalAmountCents     = 30_000L,
            perPersonAmountCents = 7_500L,
            people          = 4,
            discount        = 10,
            tax             = 5,
            timestamp       = 12345L
        )
        val id = dao.insertExpense(entity)
        val result = dao.getExpenseById(id)!!

        assertEquals("Churrasco", result.name)
        assertEquals(ExpenseCategory.FOOD.name, result.category)
        assertEquals(30_000L, result.totalAmountCents)
        assertEquals(7_500L, result.perPersonAmountCents)
        assertEquals(4, result.people)
        assertEquals(10, result.discount)
        assertEquals(5, result.tax)
        assertEquals(12345L, result.timestamp)
    }

    // ── deleteExpense ──────────────────────────────────────────────────────────

    @Test
    fun deleteExpense_removesItem() = runTest {
        val id = dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Temp"))
        val entity = dao.getExpenseById(id)!!
        dao.deleteExpense(entity)

        assertNull(dao.getExpenseById(id))
    }

    @Test
    fun deleteExpense_doesNotAffectOtherItems() = runTest {
        val id1 = dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Keep"))
        val id2 = dao.insertExpense(AndroidTestFixtures.expenseEntity(name = "Delete"))

        dao.deleteExpense(dao.getExpenseById(id2)!!)

        dao.getAllExpenses().test {
            val list = awaitItem()
            assertEquals(1, list.size)
            assertEquals("Keep", list[0].name)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── getTotalAmount ─────────────────────────────────────────────────────────

    @Test
    fun getTotalAmount_isZeroWhenEmpty() = runTest {
        dao.getTotalAmount().test {
            assertEquals(0L, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getTotalAmount_sumsSingleItem() = runTest {
        dao.insertExpense(AndroidTestFixtures.expenseEntity(totalAmountCents = 7_500L))
        dao.getTotalAmount().test {
            assertEquals(7_500L, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getTotalAmount_sumsMultipleItems() = runTest {
        dao.insertExpense(AndroidTestFixtures.expenseEntity(totalAmountCents = 5_000L))
        dao.insertExpense(AndroidTestFixtures.expenseEntity(totalAmountCents = 3_000L))
        dao.insertExpense(AndroidTestFixtures.expenseEntity(totalAmountCents = 2_000L))

        dao.getTotalAmount().test {
            assertEquals(10_000L, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getTotalAmount_updatesAfterDelete() = runTest {
        dao.insertExpense(AndroidTestFixtures.expenseEntity(totalAmountCents = 10_000L))
        val id = dao.insertExpense(AndroidTestFixtures.expenseEntity(totalAmountCents = 5_000L))

        dao.getTotalAmount().test {
            assertEquals(15_000L, awaitItem())
            dao.deleteExpense(dao.getExpenseById(id)!!)
            assertEquals(10_000L, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
