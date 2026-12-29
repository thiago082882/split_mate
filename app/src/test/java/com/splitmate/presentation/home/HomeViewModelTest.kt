package com.splitmate.presentation.home

import com.splitmate.domain.model.Money
import app.cash.turbine.test
import com.splitmate.application.usecase.GetExpensesUseCase
import com.splitmate.application.usecase.GetTotalAmountUseCase
import com.splitmate.application.usecase.GetUnreadCountUseCase
import com.splitmate.application.usecase.GetUserNameUseCase
import com.splitmate.util.MainDispatcherRule
import com.splitmate.util.TestFixtures
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private lateinit var getExpenses:    GetExpensesUseCase
    private lateinit var getTotalAmount: GetTotalAmountUseCase
    private lateinit var getUserName:    GetUserNameUseCase
    private lateinit var getUnreadCount: GetUnreadCountUseCase

    private fun buildViewModel() = HomeViewModel(
        getExpenses    = getExpenses,
        getTotalAmount = getTotalAmount,
        getUserName    = getUserName,
        getUnreadCount = getUnreadCount
    )

    @Before
    fun setUp() {
        getExpenses    = mockk()
        getTotalAmount = mockk()
        getUserName    = mockk()
        getUnreadCount = mockk()

        every { getExpenses()    } returns flowOf(emptyList())
        every { getTotalAmount() } returns flowOf(Money(0))
        every { getUserName()    } returns flowOf("")
        every { getUnreadCount() } returns flowOf(0)
    }

    // ── State loading ──────────────────────────────────────────────────────────

    @Test
    fun `state is populated from all use cases on init`() = runTest {
        val expenses = listOf(
            TestFixtures.expense(id = 1L),
            TestFixtures.expense(id = 2L),
            TestFixtures.expense(id = 3L),
            TestFixtures.expense(id = 4L),
            TestFixtures.expense(id = 5L)
        )
        every { getExpenses()    } returns flowOf(expenses)
        every { getTotalAmount() } returns flowOf(Money(50_000))
        every { getUserName()    } returns flowOf("Lucas")
        every { getUnreadCount() } returns flowOf(3)

        val vm = buildViewModel()

        vm.state.test {
            val state = awaitItem()
            assertEquals("Lucas", state.userName)
            assertEquals(Money(50_000), state.totalAmount)
            assertEquals(4, state.recentExpenses.size)
            assertEquals(3, state.unreadCount)
            assertFalse(state.isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `recentExpenses is capped at 4 items`() = runTest {
        val expenses = (1L..10L).map { TestFixtures.expense(id = it) }
        every { getExpenses() } returns flowOf(expenses)

        val vm = buildViewModel()

        vm.state.test {
            assertEquals(4, awaitItem().recentExpenses.size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `isLoading becomes false after data arrives`() = runTest {
        val vm = buildViewModel()
        vm.state.test {
            assertFalse(awaitItem().isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `empty expenses list sets recentExpenses empty`() = runTest {
        val vm = buildViewModel()
        vm.state.test {
            assertEquals(0, awaitItem().recentExpenses.size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── Intents → Effects ──────────────────────────────────────────────────────

    @Test
    fun `OnScannerClicked emits NavigateToScanner`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(HomeContract.Intent.OnScannerClicked)
            assertEquals(HomeContract.Effect.NavigateToScanner, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnHistoryClicked emits NavigateToHistory`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(HomeContract.Intent.OnHistoryClicked)
            assertEquals(HomeContract.Effect.NavigateToHistory, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnNotificationsClicked emits NavigateToNotifications`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(HomeContract.Intent.OnNotificationsClicked)
            assertEquals(HomeContract.Effect.NavigateToNotifications, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnExpenseClicked emits NavigateToDetail with correct id`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(HomeContract.Intent.OnExpenseClicked(expenseId = 7L))
            assertEquals(HomeContract.Effect.NavigateToDetail(7L), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
