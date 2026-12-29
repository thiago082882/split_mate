package com.splitmate.presentation.onboarding

import app.cash.turbine.test
import com.splitmate.application.usecase.SaveUserNameUseCase
import com.splitmate.util.MainDispatcherRule
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class OnboardingViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private lateinit var saveUserName: SaveUserNameUseCase

    @Before
    fun setUp() {
        saveUserName = mockk(relaxed = true)
    }

    private fun buildViewModel() = OnboardingViewModel(saveUserName)

    // ── Initial state ──────────────────────────────────────────────────────────

    @Test
    fun `initial state has empty name and disabled button`() = runTest {
        val vm = buildViewModel()
        vm.state.test {
            val state = awaitItem()
            assertEquals("", state.name)
            assertFalse(state.isButtonEnabled)
            assertFalse(state.isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── OnNameChanged ──────────────────────────────────────────────────────────

    @Test
    fun `OnNameChanged updates name in state`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(OnboardingContract.Intent.OnNameChanged("João"))
        vm.state.test {
            assertEquals("João", awaitItem().name)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `isButtonEnabled is true when name is not blank`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(OnboardingContract.Intent.OnNameChanged("Ana"))
        vm.state.test {
            assertTrue(awaitItem().isButtonEnabled)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `isButtonEnabled is false when name is only spaces`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(OnboardingContract.Intent.OnNameChanged("   "))
        vm.state.test {
            assertFalse(awaitItem().isButtonEnabled)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `isButtonEnabled becomes false again when name cleared`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(OnboardingContract.Intent.OnNameChanged("X"))
        vm.onIntent(OnboardingContract.Intent.OnNameChanged(""))
        vm.state.test {
            assertFalse(awaitItem().isButtonEnabled)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── OnConfirm ──────────────────────────────────────────────────────────────

    @Test
    fun `OnConfirm saves trimmed name and emits NavigateToHome`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(OnboardingContract.Intent.OnNameChanged("  Carlos  "))

        vm.effect.test {
            vm.onIntent(OnboardingContract.Intent.OnConfirm)
            assertEquals(OnboardingContract.Effect.NavigateToHome, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        coVerify(exactly = 1) { saveUserName("Carlos") }
    }

    @Test
    fun `OnConfirm does nothing when name is blank`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(OnboardingContract.Intent.OnConfirm)
            expectNoEvents()
            cancelAndIgnoreRemainingEvents()
        }

        coVerify(exactly = 0) { saveUserName(any()) }
    }

    @Test
    fun `OnConfirm does nothing when name is only spaces`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(OnboardingContract.Intent.OnNameChanged("   "))

        vm.effect.test {
            vm.onIntent(OnboardingContract.Intent.OnConfirm)
            expectNoEvents()
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnConfirm emits NavigateToHome only once even called twice`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(OnboardingContract.Intent.OnNameChanged("Lara"))

        vm.effect.test {
            vm.onIntent(OnboardingContract.Intent.OnConfirm)
            vm.onIntent(OnboardingContract.Intent.OnConfirm)
            assertEquals(OnboardingContract.Effect.NavigateToHome, awaitItem())
            assertEquals(OnboardingContract.Effect.NavigateToHome, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
