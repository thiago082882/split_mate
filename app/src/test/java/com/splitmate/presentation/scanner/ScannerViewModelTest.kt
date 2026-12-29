package com.splitmate.presentation.scanner

import io.mockk.verify
import com.splitmate.core.camera.ReceiptAnalyzer
import com.splitmate.domain.model.Money
import app.cash.turbine.test
import com.splitmate.core.camera.ReceiptScanner
import com.splitmate.core.notifications.NotificationHelper
import com.splitmate.core.provider.StringProvider
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.application.usecase.SaveSplitUseCase
import com.splitmate.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ScannerViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private lateinit var saveSplit:        SaveSplitUseCase
    private lateinit var notifHelper:      NotificationHelper
    private lateinit var strings:          StringProvider
    private lateinit var receiptScanner:   ReceiptScanner

    @Before
    fun setUp() {
        saveSplit         = mockk(relaxed = true)
        notifHelper       = mockk(relaxed = true)
        strings           = mockk(relaxed = true)
        receiptScanner    = mockk(relaxed = true)
        coEvery { saveSplit(any(), any()) } returns 1L
        every { strings.notifActionLabel() } returns "Ver"
        every { strings.notifTitle(any(), any()) } returns "Despesa salva"
        every { strings.expandedMessage(any(), any(), any(), any(), any()) } returns "Detalhes da despesa"
    }

    private fun buildViewModel() =
        ScannerViewModel(saveSplit, notifHelper, strings, receiptScanner)


    @Test
    fun `initial state is scanning with no detected value`() = runTest {
        val vm = buildViewModel()
        vm.state.test {
            val state = awaitItem()
            assertTrue(state.isScanning)
            assertNull(state.detectedValue)
            assertFalse(state.isSheetVisible)
            cancelAndIgnoreRemainingEvents()
        }
    }


    @Test
    fun `OnValueDetected opens sheet and sets detected value`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(15_000)))
        vm.state.test {
            val state = awaitItem()
            assertEquals(Money(15_000), state.detectedValue)
            assertTrue(state.isSheetVisible)
            assertFalse(state.isScanning)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnValueDetected ignored when sheet already visible`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(10_000)))
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(99_900)))
        vm.state.test {
            assertEquals(Money(10_000), awaitItem().detectedValue)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnValueDetected resets people discount tax and category`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnCategorySelected(ExpenseCategory.BAR))
        vm.onIntent(ScannerContract.Intent.OnDiscountChanged(20))
        vm.onIntent(ScannerContract.Intent.OnTaxChanged(10))
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(5_000)))
        vm.state.test {
            val state = awaitItem()
            assertEquals(ExpenseCategory.FOOD, state.category)
            assertEquals(0, state.discount)
            assertEquals(0, state.tax)
            assertEquals(2, state.people)
            cancelAndIgnoreRemainingEvents()
        }
    }


    @Test
    fun `OnDismissSheet resets state to initial`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(10_000)))
        vm.onIntent(ScannerContract.Intent.OnDismissSheet)
        vm.state.test {
            val state = awaitItem()
            assertNull(state.detectedValue)
            assertFalse(state.isSheetVisible)
            assertTrue(state.isScanning)
            cancelAndIgnoreRemainingEvents()
        }
    }


    @Test
    fun `OnCategorySelected updates category`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnCategorySelected(ExpenseCategory.TRAVEL))
        vm.state.test {
            assertEquals(ExpenseCategory.TRAVEL, awaitItem().category)
            cancelAndIgnoreRemainingEvents()
        }
    }


    @Test
    fun `OnIncreasePeople increments people`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(1_000)))
        vm.onIntent(ScannerContract.Intent.OnIncreasePeople)
        vm.state.test {
            assertEquals(3, awaitItem().people)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnDecreasePeople decrements people`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(1_000)))
        vm.onIntent(ScannerContract.Intent.OnDecreasePeople)
        vm.state.test {
            assertEquals(1, awaitItem().people)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnDecreasePeople does not go below 1`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(1_000)))
        repeat(10) { vm.onIntent(ScannerContract.Intent.OnDecreasePeople) }
        vm.state.test {
            assertEquals(1, awaitItem().people)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnIncreasePeople does not exceed 99`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(1_000)))
        repeat(200) { vm.onIntent(ScannerContract.Intent.OnIncreasePeople) }
        vm.state.test {
            assertEquals(99, awaitItem().people)
            cancelAndIgnoreRemainingEvents()
        }
    }


    @Test
    fun `OnDiscountChanged updates discount`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnDiscountChanged(15))
        vm.state.test {
            assertEquals(15, awaitItem().discount)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnTaxChanged updates tax`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnTaxChanged(12))
        vm.state.test {
            assertEquals(12, awaitItem().tax)
            cancelAndIgnoreRemainingEvents()
        }
    }


    @Test
    fun `OnManualInputToggle toggles isManualInputMode`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnManualInputToggle)
        vm.state.test {
            assertTrue(awaitItem().isManualInputMode)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnManualValueChanged updates manualValueText`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnManualValueChanged("49.90"))
        vm.state.test {
            assertEquals("49.90", awaitItem().manualValueText)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnManualValueConfirmed with valid value opens sheet`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnManualValueChanged("80.00"))
        vm.onIntent(ScannerContract.Intent.OnManualValueConfirmed)
        vm.state.test {
            val state = awaitItem()
            assertTrue(state.isSheetVisible)
            assertEquals(Money(8_000), state.detectedValue)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnManualValueConfirmed with zero emits ShowError`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnManualValueChanged("0"))
        vm.effect.test {
            vm.onIntent(ScannerContract.Intent.OnManualValueConfirmed)
            val effect = awaitItem()
            assertTrue(effect is ScannerContract.Effect.ShowError)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnManualValueConfirmed with empty text emits ShowError`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(ScannerContract.Intent.OnManualValueConfirmed)
            assertTrue(awaitItem() is ScannerContract.Effect.ShowError)
            cancelAndIgnoreRemainingEvents()
        }
    }


    @Test
    fun `adjustedTotal applies tax and discount correctly`() {
        val state = ScannerContract.State(
            detectedValue = Money(10_000),
            tax           = 10,
            discount      = 10
        )
        assertEquals(Money(9_900), state.adjustedTotal)
    }

    @Test
    fun `calculatedPerPerson divides adjustedTotal by people`() {
        val state = ScannerContract.State(
            detectedValue = Money(10_000),
            people        = 4,
            tax           = 0,
            discount      = 0
        )
        assertEquals(Money(2_500), state.calculatedPerPerson)
    }

    @Test
    fun `calculatedPerPerson is zero when people is zero`() {
        val state = ScannerContract.State(detectedValue = Money(10_000), people = 0)
        assertEquals(Money(0), state.calculatedPerPerson)
    }


    @Test
    fun `OnSplitConfirmed saves the split then emits NavigateToHome`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(20_000)))

        vm.effect.test {
            vm.onIntent(ScannerContract.Intent.OnSplitConfirmed)
            assertEquals(ScannerContract.Effect.NavigateToHome, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }

        coVerify(exactly = 1) { saveSplit(any(), any()) }
    }

    @Test
    fun `OnSplitConfirmed dispatches a system notification`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(20_000)))

        vm.effect.test {
            vm.onIntent(ScannerContract.Intent.OnSplitConfirmed)
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        coVerify(exactly = 1) {
            notifHelper.dispatch(
                emoji       = any(),
                title       = any(),
                expandedMsg = any(),
                tapUri      = any(),
                actionLabel = any(),
                actionUri   = any()
            )
        }
    }

    @Test
    fun `OnSplitConfirmed with zero total emits ShowError`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(ScannerContract.Intent.OnSplitConfirmed)
            assertTrue(awaitItem() is ScannerContract.Effect.ShowError)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `OnSplitConfirmed uses expenseName set by user`() = runTest {
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(12_000)))
        vm.onIntent(ScannerContract.Intent.OnExpenseNameChanged("Churrasco"))

        vm.onIntent(ScannerContract.Intent.OnSplitConfirmed)

        coVerify {
            saveSplit(match { it.name == "Churrasco" }, any())
        }
    }


    @Test
    fun `OnBack emits NavigateBack`() = runTest {
        val vm = buildViewModel()
        vm.effect.test {
            vm.onIntent(ScannerContract.Intent.OnBack)
            assertEquals(ScannerContract.Effect.NavigateBack, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `save failure shows error and releases the button`() = runTest {
        coEvery { saveSplit(any(), any()) } throws IllegalStateException("disk")
        val vm = buildViewModel()
        vm.onIntent(ScannerContract.Intent.OnValueDetected(Money(1_000)))

        vm.effect.test {
            vm.onIntent(ScannerContract.Intent.OnSplitConfirmed)
            assertEquals(ScannerContract.Effect.ShowError(ScannerContract.ErrorCode.SAVE_FAILED), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
        assertTrue(!vm.state.value.isSaving)
    }

    @Test
    fun `dismissing the sheet resumes scanning`() = runTest {
        val analyzer = mockk<ReceiptAnalyzer>(relaxed = true)
        every { receiptScanner.analyzer(any()) } returns analyzer
        val vm = buildViewModel()

        vm.onIntent(ScannerContract.Intent.OnDismissSheet)

        verify(exactly = 1) { analyzer.reset() }
    }
}
