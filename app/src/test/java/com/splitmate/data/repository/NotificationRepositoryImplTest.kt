package com.splitmate.data.repository

import com.splitmate.domain.model.Money
import app.cash.turbine.test
import com.splitmate.data.local.dao.NotificationDao
import com.splitmate.util.TestFixtures
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class NotificationRepositoryImplTest {

    private lateinit var dao: NotificationDao
    private lateinit var repository: NotificationRepositoryImpl

    @Before
    fun setUp() {
        dao        = mockk(relaxed = true)
        repository = NotificationRepositoryImpl(dao)
    }

    // ── getAll ─────────────────────────────────────────────────────────────────

    @Test
    fun `getAll emits mapped domain list`() = runTest {
        val entity1 = TestFixtures.notificationEntity(id = 1L)
        val entity2 = TestFixtures.notificationEntity(id = 2L, isRead = true)
        every { dao.getAll() } returns flowOf(listOf(entity1, entity2))

        repository.getAll().test {
            val list = awaitItem()
            assertEquals(2, list.size)
            assertEquals(false, list[0].isRead)
            assertEquals(true, list[1].isRead)
            awaitComplete()
        }
    }

    @Test
    fun `getAll emits empty list when dao is empty`() = runTest {
        every { dao.getAll() } returns flowOf(emptyList())

        repository.getAll().test {
            assertEquals(emptyList<Any>(), awaitItem())
            awaitComplete()
        }
    }

    // ── getUnreadCount ─────────────────────────────────────────────────────────

    @Test
    fun `getUnreadCount emits count from dao`() = runTest {
        every { dao.getUnreadCount() } returns flowOf(3)

        repository.getUnreadCount().test {
            assertEquals(3, awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `getUnreadCount emits zero when all read`() = runTest {
        every { dao.getUnreadCount() } returns flowOf(0)

        repository.getUnreadCount().test {
            assertEquals(0, awaitItem())
            awaitComplete()
        }
    }

    // ── insert ─────────────────────────────────────────────────────────────────

    @Test
    fun `insert delegates to dao and returns id`() = runTest {
        val notification = TestFixtures.notification(id = 0L)
        coEvery { dao.insert(any()) } returns 10L

        val result = repository.insert(notification)

        assertEquals(10L, result)
        coVerify(exactly = 1) { dao.insert(any()) }
    }

    @Test
    fun `insert passes correct entity fields to dao`() = runTest {
        val notification = TestFixtures.notification(
            expenseId     = 5L,
            categoryLabel = "Bar",
            perPerson     = Money(7_500),
            totalAmount   = Money(22_500),
            people        = 3
        )
        coEvery { dao.insert(any()) } returns 1L

        repository.insert(notification)

        coVerify {
            dao.insert(
                match { entity ->
                    entity.expenseId     == 5L &&
                    entity.categoryLabel == "Bar" &&
                    entity.perPersonCents == 7_500L &&
                    entity.totalAmountCents == 22_500L &&
                    entity.people        == 3
                }
            )
        }
    }

    // ── markAsRead ─────────────────────────────────────────────────────────────

    @Test
    fun `markAsRead calls dao with correct id`() = runTest {
        repository.markAsRead(7L)
        coVerify(exactly = 1) { dao.markAsRead(7L) }
    }

    // ── markAllAsRead ──────────────────────────────────────────────────────────

    @Test
    fun `markAllAsRead calls dao`() = runTest {
        repository.markAllAsRead()
        coVerify(exactly = 1) { dao.markAllAsRead() }
    }

    // ── delete ─────────────────────────────────────────────────────────────────

    @Test
    fun `delete calls dao with correct id`() = runTest {
        repository.delete(4L)
        coVerify(exactly = 1) { dao.delete(4L) }
    }

    // ── clearAll ───────────────────────────────────────────────────────────────

    @Test
    fun `clearAll calls dao`() = runTest {
        repository.clearAll()
        coVerify(exactly = 1) { dao.clearAll() }
    }
}
