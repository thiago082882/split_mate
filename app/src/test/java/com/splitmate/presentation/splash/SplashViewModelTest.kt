package com.splitmate.presentation.splash

import app.cash.turbine.test
import com.splitmate.application.usecase.GetUserNameUseCase
import com.splitmate.util.MainDispatcherRule
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SplashViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private lateinit var getUserName: GetUserNameUseCase

    @Before
    fun setUp() {
        getUserName = mockk()
    }

    private fun buildViewModel() = SplashViewModel(getUserName)

    @Test
    fun `emits NavigateToOnboarding when name is blank`() = runTest {
        every { getUserName() } returns flowOf("")

        val vm = buildViewModel()

        vm.effect.test {
            advanceTimeBy(2_000)
            assertEquals(SplashContract.Effect.NavigateToOnboarding, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `emits NavigateToHome when name is set`() = runTest {
        every { getUserName() } returns flowOf("Maria")

        val vm = buildViewModel()

        vm.effect.test {
            advanceTimeBy(2_000)
            assertEquals(SplashContract.Effect.NavigateToHome, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `emits NavigateToOnboarding for whitespace-only name`() = runTest {
        every { getUserName() } returns flowOf("   ")

        val vm = buildViewModel()

        vm.effect.test {
            advanceTimeBy(2_000)
            assertEquals(SplashContract.Effect.NavigateToOnboarding, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `emits NavigateToHome for name with spaces around`() = runTest {
        every { getUserName() } returns flowOf("  Pedro  ")

        val vm = buildViewModel()

        vm.effect.test {
            advanceTimeBy(2_000)
            assertEquals(SplashContract.Effect.NavigateToHome, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
