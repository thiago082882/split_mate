package com.splitmate.presentation.history

import app.cash.turbine.test
import com.splitmate.application.usecase.GetExpensesUseCase
import com.splitmate.util.MainDispatcherRule
import com.splitmate.util.TestFixtures
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HistoryViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private lateinit var getExpenses: GetExpensesUseCase

    @Before
    fun setUp() {
        getExpenses = mockk()
        every { getExpenses() } returns flowOf(emptyList())
    }

    private fun buildViewModel() = HistoryViewModel(getExpenses)

    // ── State ──────────────────────────────────────────────────────────────────

    @Test
    fun `state loads expenses on init`() = runTest {
        val expenses = listOf(TestFixtures.expense(id = 1L), TestFixtures.expense(id = 2L))
        every { getExpenses() } returns flowOf(expenses)

        val vm = buildViewModel()

        vm.state.test {
            val state = awaitItem()
            assertEquals(2, state.expenses.size)
            assertFalse(state.isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `state has empty list and isLoading false initially with empty repo`() = runTest {
        val vm = buildViewModel()

        vm.state.test {
            val state = awaitItem()
            assertEquals(0, state.expenses.size)
            assertFalse(state.isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `state updates when new list emitted`() = runTest {
        // A Channel-backed flow suspends between sends, so the ViewModel's init
        // coroutine pauses waiting for items. This lets turbine subscribe and see
        // each intermediate state instead of only the final replayed StateFlow value.
        val channel = Channel<List<com.splitmate.domain.model.Expense>>(Channel.UNLIMITED)
        every { getExpenses() } returns channel.receiveAsFlow()

        val vm = buildViewModel()

        vm.state.test {
            // consume the initial empty state emitted before any channel items arrive
            awaitItem()

            channel.send(listOf(TestFixtures.expense(id = 1L)))
            assertEquals(1, awaitItem().expenses.size)

            channel.send(listOf(TestFixtures.expense(id = 1L), TestFixtures.expense(id = 2L)))
            assertEquals(2, awaitItem().expenses.size)

            channel.close()
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── Intents → Effects ──────────────────────────────────────────────────────

    @Test
    fun `OnBack emits NavigateBack`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(HistoryContract.Intent.OnBack)
            assertEquals(HistoryContract.Effect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnExpenseClicked emits NavigateToDetail with correct id`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(HistoryContract.Intent.OnExpenseClicked(id = 42L))
            assertEquals(HistoryContract.Effect.NavigateToDetail(42L), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `multiple OnExpenseClicked emit separate effects`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(HistoryContract.Intent.OnExpenseClicked(id = 1L))
            vm.onIntent(HistoryContract.Intent.OnExpenseClicked(id = 2L))
            assertEquals(HistoryContract.Effect.NavigateToDetail(1L), awaitItem())
            assertEquals(HistoryContract.Effect.NavigateToDetail(2L), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
