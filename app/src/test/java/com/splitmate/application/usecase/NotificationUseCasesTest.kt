package com.splitmate.application.usecase

import app.cash.turbine.test
import com.splitmate.domain.repository.NotificationRepository
import com.splitmate.util.TestFixtures
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class NotificationUseCasesTest {

    private lateinit var repo: NotificationRepository

    @Before
    fun setUp() {
        repo = mockk(relaxed = true)
    }

    // ── GetNotificationsUseCase ────────────────────────────────────────────────

    @Test
    fun `GetNotificationsUseCase emits list from repository`() = runTest {
        val list = listOf(
            TestFixtures.notification(id = 1L),
            TestFixtures.notification(id = 2L, isRead = true)
        )
        every { repo.getAll() } returns flowOf(list)

        GetNotificationsUseCase(repo)().test {
            val result = awaitItem()
            assertEquals(2, result.size)
            assertEquals(false, result[0].isRead)
            assertEquals(true, result[1].isRead)
            awaitComplete()
        }
    }

    @Test
    fun `GetNotificationsUseCase emits empty list`() = runTest {
        every { repo.getAll() } returns flowOf(emptyList())

        GetNotificationsUseCase(repo)().test {
            assertEquals(0, awaitItem().size)
            awaitComplete()
        }
    }

    // ── GetUnreadCountUseCase ──────────────────────────────────────────────────

    @Test
    fun `GetUnreadCountUseCase emits count from repository`() = runTest {
        every { repo.getUnreadCount() } returns flowOf(5)

        GetUnreadCountUseCase(repo)().test {
            assertEquals(5, awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `GetUnreadCountUseCase emits zero`() = runTest {
        every { repo.getUnreadCount() } returns flowOf(0)

        GetUnreadCountUseCase(repo)().test {
            assertEquals(0, awaitItem())
            awaitComplete()
        }
    }

    // ── SaveNotificationUseCase ────────────────────────────────────────────────

    @Test
    fun `SaveNotificationUseCase delegates to repository`() = runTest {
        val notification = TestFixtures.notification()
        SaveNotificationUseCase(repo)(notification)
        coVerify(exactly = 1) { repo.insert(notification) }
    }

    // ── MarkNotificationReadUseCase ────────────────────────────────────────────

    @Test
    fun `MarkNotificationReadUseCase delegates id to repository`() = runTest {
        MarkNotificationReadUseCase(repo)(8L)
        coVerify(exactly = 1) { repo.markAsRead(8L) }
    }

    // ── MarkAllNotificationsReadUseCase ────────────────────────────────────────

    @Test
    fun `MarkAllNotificationsReadUseCase delegates to repository`() = runTest {
        MarkAllNotificationsReadUseCase(repo)()
        coVerify(exactly = 1) { repo.markAllAsRead() }
    }

    // ── DeleteNotificationUseCase ──────────────────────────────────────────────

    @Test
    fun `DeleteNotificationUseCase delegates id to repository`() = runTest {
        DeleteNotificationUseCase(repo)(12L)
        coVerify(exactly = 1) { repo.delete(12L) }
    }

    // ── ClearAllNotificationsUseCase ───────────────────────────────────────────

    @Test
    fun `ClearAllNotificationsUseCase delegates to repository`() = runTest {
        ClearAllNotificationsUseCase(repo)()
        coVerify(exactly = 1) { repo.clearAll() }
    }
}
