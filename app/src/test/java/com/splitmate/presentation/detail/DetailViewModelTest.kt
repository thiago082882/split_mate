package com.splitmate.presentation.detail

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.splitmate.application.usecase.DeleteExpenseUseCase
import com.splitmate.application.usecase.GetExpenseByIdUseCase
import com.splitmate.navigation.Screen
import com.splitmate.util.MainDispatcherRule
import com.splitmate.util.TestFixtures
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DetailViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private lateinit var getById:    GetExpenseByIdUseCase
    private lateinit var deleteById: DeleteExpenseUseCase

    @Before
    fun setUp() {
        getById    = mockk(relaxed = true)
        deleteById = mockk(relaxed = true)
    }

    private fun buildViewModel(expenseId: Long = 1L) = DetailViewModel(
        savedStateHandle = SavedStateHandle(mapOf(Screen.Detail.ARG_EXPENSE_ID to expenseId)),
        getById          = getById,
        deleteById       = deleteById
    )

    // ── loadExpense ────────────────────────────────────────────────────────────

    @Test
    fun `state loads expense on init`() = runTest {
        val expense = TestFixtures.expense(id = 1L, name = "Cinema")
        coEvery { getById(1L) } returns expense

        val vm = buildViewModel(expenseId = 1L)

        vm.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertNotNull(state.expense)
            assertEquals("Cinema", state.expense?.name)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `state has null expense and isLoading false when not found`() = runTest {
        coEvery { getById(99L) } returns null

        val vm = buildViewModel(expenseId = 99L)

        vm.state.test {
            val state = awaitItem()
            assertNull(state.expense)
            assertFalse(state.isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── OnBack ─────────────────────────────────────────────────────────────────

    @Test
    fun `OnBack emits NavigateBack`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(DetailContract.Intent.OnBack)
            assertEquals(DetailContract.Effect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── OnShare ────────────────────────────────────────────────────────────────

    @Test
    fun `OnShare emits ShareExpense when expense loaded`() = runTest {
        val expense = TestFixtures.expense(id = 1L)
        coEvery { getById(1L) } returns expense

        val vm = buildViewModel(expenseId = 1L)

        vm.state.test { awaitItem(); cancelAndIgnoreRemainingEvents() }

        vm.effect.test {
            vm.onIntent(DetailContract.Intent.OnShare)
            val effect = awaitItem()
            assertTrue(effect is DetailContract.Effect.ShareExpense)
            assertEquals(expense, (effect as DetailContract.Effect.ShareExpense).expense)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnShare does not emit when expense is null`() = runTest {
        coEvery { getById(99L) } returns null

        val vm = buildViewModel(expenseId = 99L)
        vm.state.test { awaitItem(); cancelAndIgnoreRemainingEvents() }

        vm.effect.test {
            vm.onIntent(DetailContract.Intent.OnShare)
            expectNoEvents()
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── OnDelete ───────────────────────────────────────────────────────────────

    @Test
    fun `OnDelete calls deleteById and emits ExpenseDeleted`() = runTest {
        val expense = TestFixtures.expense(id = 1L)
        coEvery { getById(1L) } returns expense

        val vm = buildViewModel(expenseId = 1L)
        vm.state.test { awaitItem(); cancelAndIgnoreRemainingEvents() }

        vm.effect.test {
            vm.onIntent(DetailContract.Intent.OnDelete)
            assertEquals(DetailContract.Effect.ExpenseDeleted, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        coVerify(exactly = 1) { deleteById(expense) }
    }

    @Test
    fun `OnDelete still emits ExpenseDeleted when expense is null`() = runTest {
        coEvery { getById(1L) } returns null

        val vm = buildViewModel(expenseId = 1L)
        vm.state.test { awaitItem(); cancelAndIgnoreRemainingEvents() }

        vm.effect.test {
            vm.onIntent(DetailContract.Intent.OnDelete)
            assertEquals(DetailContract.Effect.ExpenseDeleted, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `delete failure reports error instead of leaving the screen`() = runTest {
        coEvery { getById(1L) } returns TestFixtures.expense(id = 1L)
        coEvery { deleteById(any()) } throws IllegalStateException("disk")
        val vm = buildViewModel()

        vm.effect.test {
            vm.onIntent(DetailContract.Intent.OnDelete)
            assertEquals(DetailContract.Effect.ShowActionError, awaitItem())
            expectNoEvents()
        }
    }
}
