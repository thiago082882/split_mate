package com.splitmate.data.dao

import androidx.test.ext.junit.runners.AndroidJUnit4
import app.cash.turbine.test
import com.splitmate.data.local.SplitMateDatabase
import com.splitmate.data.local.dao.NotificationDao
import com.splitmate.util.AndroidTestFixtures
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class NotificationDaoTest {

    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    @Inject lateinit var db:  SplitMateDatabase
    @Inject lateinit var dao: NotificationDao

    @Before
    fun setUp() { hiltRule.inject() }

    @After
    fun tearDown() { db.close() }

    // ── getAll ─────────────────────────────────────────────────────────────────

    @Test
    fun getAll_emptyInitially() = runTest {
        dao.getAll().test {
            assertTrue(awaitItem().isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getAll_returnsInsertedItems() = runTest {
        dao.insert(AndroidTestFixtures.notificationEntity(categoryLabel = "Comida"))
        dao.insert(AndroidTestFixtures.notificationEntity(categoryLabel = "Bar"))

        dao.getAll().test {
            assertEquals(2, awaitItem().size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getAll_orderedByTimestampDesc() = runTest {
        dao.insert(AndroidTestFixtures.notificationEntity(categoryLabel = "Old", timestamp = 1000L))
        dao.insert(AndroidTestFixtures.notificationEntity(categoryLabel = "New", timestamp = 9000L))

        dao.getAll().test {
            val list = awaitItem()
            assertEquals("New", list[0].categoryLabel)
            assertEquals("Old", list[1].categoryLabel)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getAll_updatesAfterInsert() = runTest {
        dao.getAll().test {
            assertTrue(awaitItem().isEmpty())
            dao.insert(AndroidTestFixtures.notificationEntity())
            assertEquals(1, awaitItem().size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getAll_updatesAfterDelete() = runTest {
        val id = dao.insert(AndroidTestFixtures.notificationEntity())
        dao.getAll().test {
            assertEquals(1, awaitItem().size)
            dao.delete(id)
            assertTrue(awaitItem().isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun insert_persistsAllFields() = runTest {
        val entity = AndroidTestFixtures.notificationEntity(
            expenseId     = 7L,
            categoryLabel = "Viagem",
            perPersonCents     = 25_000L,
            totalAmountCents   = 100_000L,
            people        = 4,
            isRead        = false,
            timestamp     = 99999L
        )
        val id = dao.insert(entity)

        dao.getAll().test {
            val item = awaitItem().first { it.id == id }
            assertEquals(7L, item.expenseId)
            assertEquals("Viagem", item.categoryLabel)
            assertEquals(25_000L, item.perPersonCents)
            assertEquals(100_000L, item.totalAmountCents)
            assertEquals(4, item.people)
            assertFalse(item.isRead)
            assertEquals(99999L, item.timestamp)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── getUnreadCount ─────────────────────────────────────────────────────────

    @Test
    fun getUnreadCount_isZeroWhenEmpty() = runTest {
        dao.getUnreadCount().test {
            assertEquals(0, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getUnreadCount_countsUnreadOnly() = runTest {
        dao.insert(AndroidTestFixtures.notificationEntity(isRead = false))
        dao.insert(AndroidTestFixtures.notificationEntity(isRead = false))
        dao.insert(AndroidTestFixtures.notificationEntity(isRead = true))

        dao.getUnreadCount().test {
            assertEquals(2, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun getUnreadCount_updatesAfterMarkAsRead() = runTest {
        val id = dao.insert(AndroidTestFixtures.notificationEntity(isRead = false))

        dao.getUnreadCount().test {
            assertEquals(1, awaitItem())
            dao.markAsRead(id)
            assertEquals(0, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── markAsRead ─────────────────────────────────────────────────────────────

    @Test
    fun markAsRead_setsIsReadTrue() = runTest {
        val id = dao.insert(AndroidTestFixtures.notificationEntity(isRead = false))
        dao.markAsRead(id)

        dao.getAll().test {
            val item = awaitItem().first { it.id == id }
            assertTrue(item.isRead)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun markAsRead_doesNotAffectOtherItems() = runTest {
        val id1 = dao.insert(AndroidTestFixtures.notificationEntity(isRead = false))
        val id2 = dao.insert(AndroidTestFixtures.notificationEntity(isRead = false))
        dao.markAsRead(id1)

        dao.getAll().test {
            val list = awaitItem()
            assertTrue(list.first { it.id == id1 }.isRead)
            assertFalse(list.first { it.id == id2 }.isRead)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── markAllAsRead ──────────────────────────────────────────────────────────

    @Test
    fun markAllAsRead_marksAllNotifications() = runTest {
        repeat(3) { dao.insert(AndroidTestFixtures.notificationEntity(isRead = false)) }
        dao.markAllAsRead()

        dao.getAll().test {
            val list = awaitItem()
            assertTrue(list.all { it.isRead })
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun markAllAsRead_doesNothingOnEmptyTable() = runTest {
        dao.markAllAsRead()
        dao.getUnreadCount().test {
            assertEquals(0, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── delete ─────────────────────────────────────────────────────────────────

    @Test
    fun delete_removesOnlyTargetItem() = runTest {
        val id1 = dao.insert(AndroidTestFixtures.notificationEntity(categoryLabel = "Keep"))
        val id2 = dao.insert(AndroidTestFixtures.notificationEntity(categoryLabel = "Delete"))
        dao.delete(id2)

        dao.getAll().test {
            val list = awaitItem()
            assertEquals(1, list.size)
            assertEquals(id1, list[0].id)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun delete_silentlyIgnoresMissingId() = runTest {
        dao.insert(AndroidTestFixtures.notificationEntity())
        dao.delete(9999L)

        dao.getAll().test {
            assertEquals(1, awaitItem().size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── clearAll ───────────────────────────────────────────────────────────────

    @Test
    fun clearAll_removesAllItems() = runTest {
        repeat(5) { dao.insert(AndroidTestFixtures.notificationEntity()) }
        dao.clearAll()

        dao.getAll().test {
            assertTrue(awaitItem().isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun clearAll_doesNothingOnEmptyTable() = runTest {
        dao.clearAll()
        dao.getAll().test {
            assertTrue(awaitItem().isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
