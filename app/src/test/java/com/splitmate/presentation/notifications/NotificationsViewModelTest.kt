package com.splitmate.presentation.notifications

import app.cash.turbine.test
import com.splitmate.application.usecase.ClearAllNotificationsUseCase
import com.splitmate.application.usecase.DeleteNotificationUseCase
import com.splitmate.application.usecase.GetNotificationsUseCase
import com.splitmate.application.usecase.MarkAllNotificationsReadUseCase
import com.splitmate.application.usecase.MarkNotificationReadUseCase
import com.splitmate.util.MainDispatcherRule
import com.splitmate.util.TestFixtures
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class NotificationsViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private lateinit var getNotifications:   GetNotificationsUseCase
    private lateinit var markRead:           MarkNotificationReadUseCase
    private lateinit var markAllRead:        MarkAllNotificationsReadUseCase
    private lateinit var deleteNotification: DeleteNotificationUseCase
    private lateinit var clearAll:           ClearAllNotificationsUseCase

    @Before
    fun setUp() {
        getNotifications   = mockk()
        markRead           = mockk(relaxed = true)
        markAllRead        = mockk(relaxed = true)
        deleteNotification = mockk(relaxed = true)
        clearAll           = mockk(relaxed = true)

        every { getNotifications() } returns flowOf(emptyList())
    }

    private fun buildViewModel() = NotificationsViewModel(
        getNotifications   = getNotifications,
        markRead           = markRead,
        markAllRead        = markAllRead,
        deleteNotification = deleteNotification,
        clearAll           = clearAll
    )

    // ── State ──────────────────────────────────────────────────────────────────

    @Test
    fun `state loads notifications on init`() = runTest {
        val notifs = listOf(
            TestFixtures.notification(id = 1L, isRead = false),
            TestFixtures.notification(id = 2L, isRead = true)
        )
        every { getNotifications() } returns flowOf(notifs)

        val vm = buildViewModel()

        vm.state.test {
            val state = awaitItem()
            assertEquals(2, state.notifications.size)
            assertFalse(state.isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `isEmpty is true when no notifications`() = runTest {
        val vm = buildViewModel()
        vm.state.test {
            assertTrue(awaitItem().isEmpty)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `isEmpty is false when notifications present`() = runTest {
        every { getNotifications() } returns flowOf(listOf(TestFixtures.notification()))
        val vm = buildViewModel()
        vm.state.test {
            assertFalse(awaitItem().isEmpty)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── OnBack ─────────────────────────────────────────────────────────────────

    @Test
    fun `OnBack emits NavigateBack`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(NotificationsContract.Intent.OnBack)
            assertEquals(NotificationsContract.Effect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── OnMarkAllRead ──────────────────────────────────────────────────────────

    @Test
    fun `OnMarkAllRead calls markAllRead use case`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(NotificationsContract.Intent.OnMarkAllRead)
        coVerify(exactly = 1) { markAllRead() }
    }

    // ── OnClearAll ─────────────────────────────────────────────────────────────

    @Test
    fun `OnClearAll calls clearAll use case`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(NotificationsContract.Intent.OnClearAll)
        coVerify(exactly = 1) { clearAll() }
    }

    // ── OnNotificationClicked ──────────────────────────────────────────────────

    @Test
    fun `OnNotificationClicked marks as read and emits NavigateToDetail`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(NotificationsContract.Intent.OnNotificationClicked(id = 3L, expenseId = 9L))
            assertEquals(NotificationsContract.Effect.NavigateToDetail(9L), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
        coVerify(exactly = 1) { markRead(3L) }
    }

    // ── OnPayClicked ───────────────────────────────────────────────────────────

    @Test
    fun `OnPayClicked emits NavigateToDetail`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(NotificationsContract.Intent.OnPayClicked(expenseId = 5L))
            assertEquals(NotificationsContract.Effect.NavigateToDetail(5L), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── OnDeleteNotification ───────────────────────────────────────────────────

    @Test
    fun `OnDeleteNotification calls deleteNotification use case`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(NotificationsContract.Intent.OnDeleteNotification(id = 11L))
        coVerify(exactly = 1) { deleteNotification(11L) }
    }
}
