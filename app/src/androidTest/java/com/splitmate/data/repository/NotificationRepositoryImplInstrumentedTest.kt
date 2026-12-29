package com.splitmate.data.repository

import com.splitmate.domain.model.Money
import androidx.test.ext.junit.runners.AndroidJUnit4
import app.cash.turbine.test
import com.splitmate.data.local.SplitMateDatabase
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
class NotificationRepositoryImplInstrumentedTest {

    @get:Rule val hiltRule = HiltAndroidRule(this)

    @Inject lateinit var db:         SplitMateDatabase
    @Inject lateinit var repository: NotificationRepositoryImpl

    @Before fun setUp() { hiltRule.inject() }
    @After  fun tearDown() { db.close() }

    @Test fun getAll_emptyInitially() = runTest {
        repository.getAll().test { assertTrue(awaitItem().isEmpty()); cancelAndIgnoreRemainingEvents() }
    }

    @Test fun getAll_returnsMappedDomainObjects() = runTest {
        repository.insert(AndroidTestFixtures.notification(categoryLabel = "Comida", isRead = false))
        repository.getAll().test {
            val list = awaitItem()
            assertEquals(1, list.size); assertEquals("Comida", list[0].categoryLabel)
            assertFalse(list[0].isRead); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun getAll_orderedNewestFirst() = runTest {
        repository.insert(AndroidTestFixtures.notification(categoryLabel = "Old", timestamp = 1000L))
        repository.insert(AndroidTestFixtures.notification(categoryLabel = "New", timestamp = 9000L))
        repository.getAll().test {
            val list = awaitItem()
            assertEquals("New", list[0].categoryLabel); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun insert_returnsPositiveId() = runTest {
        assertTrue(repository.insert(AndroidTestFixtures.notification()) > 0L)
    }

    @Test fun insert_persistsAllFields() = runTest {
        val id = repository.insert(AndroidTestFixtures.notification(
            expenseId = 3L, categoryLabel = "Bar", perPerson = Money(6_000),
            totalAmount = Money(18_000), people = 3, isRead = false, timestamp = 55555L
        ))
        repository.getAll().test {
            val item = awaitItem().first { it.id == id }
            assertEquals(3L, item.expenseId); assertEquals("Bar", item.categoryLabel)
            assertEquals(Money(6_000), item.perPerson); assertFalse(item.isRead)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun getUnreadCount_countsOnlyUnread() = runTest {
        repository.insert(AndroidTestFixtures.notification(isRead = false))
        repository.insert(AndroidTestFixtures.notification(isRead = false))
        repository.insert(AndroidTestFixtures.notification(isRead = true))
        repository.getUnreadCount().test {
            assertEquals(2, awaitItem()); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun getUnreadCount_decreasesAfterMarkAsRead() = runTest {
        val id = repository.insert(AndroidTestFixtures.notification(isRead = false))
        repository.getUnreadCount().test {
            assertEquals(1, awaitItem()); repository.markAsRead(id)
            assertEquals(0, awaitItem()); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun markAsRead_setsTrue() = runTest {
        val id = repository.insert(AndroidTestFixtures.notification(isRead = false))
        repository.markAsRead(id)
        repository.getAll().test {
            assertTrue(awaitItem().first { it.id == id }.isRead); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun markAllAsRead_marksEvery() = runTest {
        repeat(4) { repository.insert(AndroidTestFixtures.notification(isRead = false)) }
        repository.markAllAsRead()
        repository.getAll().test {
            assertTrue(awaitItem().all { it.isRead }); cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun delete_removesOnlyTarget() = runTest {
        val id1 = repository.insert(AndroidTestFixtures.notification(categoryLabel = "Keep"))
        val id2 = repository.insert(AndroidTestFixtures.notification(categoryLabel = "Delete"))
        repository.delete(id2)
        repository.getAll().test {
            val list = awaitItem(); assertEquals(1, list.size); assertEquals(id1, list[0].id)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun clearAll_removesAll() = runTest {
        repeat(3) { repository.insert(AndroidTestFixtures.notification()) }
        repository.clearAll()
        repository.getAll().test { assertTrue(awaitItem().isEmpty()); cancelAndIgnoreRemainingEvents() }
    }

    @Test fun clearAll_thenInsert_works() = runTest {
        repeat(2) { repository.insert(AndroidTestFixtures.notification()) }
        repository.clearAll()
        repository.insert(AndroidTestFixtures.notification(categoryLabel = "New"))
        repository.getAll().test {
            val list = awaitItem(); assertEquals(1, list.size)
            assertEquals("New", list[0].categoryLabel); cancelAndIgnoreRemainingEvents()
        }
    }
}
