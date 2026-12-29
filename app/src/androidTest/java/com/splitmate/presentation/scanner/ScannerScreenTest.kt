package com.splitmate.presentation.scanner

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.splitmate.MainActivity
import com.splitmate.di.FakeUserRepository
import com.splitmate.domain.repository.UserRepository
import dagger.hilt.android.testing.*
import org.junit.*
import androidx.test.rule.GrantPermissionRule
import android.Manifest
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest @RunWith(AndroidJUnit4::class)
class ScannerScreenTest {

    @get:Rule(order = -1)
    val permissionRule: GrantPermissionRule =
        GrantPermissionRule.grant(Manifest.permission.CAMERA)

    @get:Rule(order=0) val hiltRule    = HiltAndroidRule(this)
    @get:Rule(order=1) val composeRule = createAndroidComposeRule<MainActivity>()
    @Inject lateinit var userRepository: UserRepository

    @Before fun setUp() { hiltRule.inject(); (userRepository as FakeUserRepository).setName("Teste") }

    private fun goToScanner() {
        composeRule.waitForIdle()
        // Use testTag for reliable click on the scan FAB
        composeRule.onNode(hasTestTag("btn_scan")).performClick()
        composeRule.waitForIdle()
    }

    private fun openSplitSheet(value: String = "150") {
        goToScanner()
        composeRule.onNode(hasTestTag("btn_manual_input")).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("0,00", substring=true)).performTextInput(value)
        composeRule.onNode(hasText("Usar este valor", substring=true)).performClick()
        composeRule.waitForIdle()
    }

    @Test fun manualInputButton_isVisible() {
        goToScanner()
        composeRule.onNode(hasText("Digitar", substring=true)).assertIsDisplayed()
    }

    @Test fun tapManualInput_showsDialog() {
        goToScanner()
        composeRule.onNode(hasText("Digitar", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Informar valor manualmente", substring=true)).assertIsDisplayed()
    }

    @Test fun manualInput_cancelDismissesDialog() {
        goToScanner()
        composeRule.onNode(hasTestTag("btn_manual_input")).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasTestTag("btn_manual_cancel")).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasTestTag("btn_manual_input")).assertIsDisplayed()
    }

    @Test fun manualInput_prefixIsVisible() {
        goToScanner()
        composeRule.onNode(hasText("Digitar", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("R\$", substring=true)).assertExists()
    }

    @Test fun validValue_opensSplitSheet() {
        openSplitSheet("150")
        composeRule.onNode(hasText("VALOR DETETADO", substring=true)).assertIsDisplayed()
    }

    @Test fun splitSheet_showsPeopleCounter() {
        openSplitSheet()
        composeRule.onNode(hasTestTag("section_people")).assertIsDisplayed()
    }

    @Test fun splitSheet_showsCategorySelector() {
        openSplitSheet()
        composeRule.onNode(hasText("TIPO DE GASTO", substring=true)).assertIsDisplayed()
    }

    @Test fun splitSheet_showsDiscountField() {
        openSplitSheet()
        composeRule.onNode(hasText("DESCONTO", substring=true)).assertIsDisplayed()
    }

    @Test fun splitSheet_showsTaxField() {
        openSplitSheet()
        composeRule.onNode(hasText("TAXA", substring=true)).assertIsDisplayed()
    }

    @Test fun splitSheet_showsAllCategories() {
        openSplitSheet()
        composeRule.onNodeWithText("Comida",    substring=true).assertExists()
        composeRule.onNodeWithText("Bar",       substring=true).assertExists()
        composeRule.onNodeWithText("Transporte",substring=true).assertExists()
    }

    @Test fun splitSheet_showsSplitButton() {
        openSplitSheet()
        composeRule.onNode(hasText("Dividir", substring=true)).assertIsDisplayed()
    }

    @Test fun splitSheet_showsDetectedValue() {
        openSplitSheet("200")
        composeRule.onNodeWithText("200", substring=true).assertExists()
    }

    @Test fun splitSheet_dismissReturnsToScanning() {
        openSplitSheet()
        composeRule.onNode(hasTestTag("btn_split_cancel")).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasTestTag("btn_manual_input")).assertIsDisplayed()
    }

    @Test fun splitSheet_nameFieldIsPresent() {
        openSplitSheet()
        composeRule.onNode(hasText("Nome (opcional)", substring=true)).assertExists()
    }

    @Test fun backButton_returnsToHome() {
        goToScanner()
        composeRule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
        composeRule.onNode(hasText("TOTAL COMPARTILHADO", substring=true)).assertIsDisplayed()
    }

    @Test fun dividirButton_showsPerPersonValue() {
        openSplitSheet("100")
        composeRule.onNode(hasText("/pessoa", substring=true)).assertExists()
    }
}
