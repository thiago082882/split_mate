package com.splitmate.navigation

import com.splitmate.domain.model.Money
import android.Manifest
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.GrantPermissionRule
import com.splitmate.MainActivity
import com.splitmate.data.local.SplitMateDatabase
import com.splitmate.di.FakeUserRepository
import com.splitmate.domain.repository.ExpenseRepository
import com.splitmate.domain.repository.UserRepository
import com.splitmate.util.AndroidTestFixtures
import dagger.hilt.android.testing.*
import kotlinx.coroutines.test.runTest
import org.junit.*
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest @RunWith(AndroidJUnit4::class)
class NavigationFlowTest {

    @get:Rule(order = -1)
    val permissionRule: GrantPermissionRule =
        GrantPermissionRule.grant(Manifest.permission.CAMERA, Manifest.permission.POST_NOTIFICATIONS)


    @get:Rule(order=0) val hiltRule    = HiltAndroidRule(this)
    @get:Rule(order=1) val composeRule = createAndroidComposeRule<MainActivity>()
    @Inject lateinit var userRepository:    UserRepository
    @Inject lateinit var expenseRepository: ExpenseRepository
    @Inject lateinit var db: SplitMateDatabase

    @Before fun setUp() { hiltRule.inject() }
    @After  fun tearDown() { db.close() }

    @Test fun firstRun_navigatesToOnboarding() {
        (userRepository as FakeUserRepository).setName("")
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Como podemos", substring=true)).assertIsDisplayed()
    }

    @Test fun returningUser_navigatesToHome() {
        (userRepository as FakeUserRepository).setName("Maria")
        composeRule.waitForIdle()
        composeRule.onNode(hasText("TOTAL COMPARTILHADO", substring=true)).assertIsDisplayed()
    }

    @Test fun onboarding_completesAndGoesToHome() {
        (userRepository as FakeUserRepository).setName("")
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Digita o teu nome", substring=true)).performTextInput("Carlos")
        composeRule.onNode(hasText("Tudo pronto!", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("TOTAL COMPARTILHADO", substring=true)).assertIsDisplayed()
    }

    @Test fun home_to_scanner_back_to_home() {
        (userRepository as FakeUserRepository).setName("Test")
        composeRule.waitForIdle()
        composeRule.onNode(hasTestTag("btn_scan")).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasTestTag("btn_manual_input")).assertIsDisplayed()
        composeRule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
        composeRule.onNode(hasText("TOTAL COMPARTILHADO", substring=true)).assertIsDisplayed()
    }

    @Test fun home_to_history_to_detail_backStack() = runTest {
        (userRepository as FakeUserRepository).setName("Test")
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Rodízio"))
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Ver tudo", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Rodízio", substring=true).assertIsDisplayed()
        composeRule.onNodeWithText("Rodízio", substring=true).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Detalhes", substring=true)).assertIsDisplayed()
        composeRule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Histórico", substring=true)).assertIsDisplayed()
    }

    @Test fun history_back_to_home() {
        (userRepository as FakeUserRepository).setName("Test")
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Ver tudo", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
        composeRule.onNode(hasText("TOTAL COMPARTILHADO", substring=true)).assertIsDisplayed()
    }

    @Test fun scanner_manualFlow_splitSheetVisible() {
        (userRepository as FakeUserRepository).setName("Test")
        composeRule.waitForIdle()
        composeRule.onNode(hasTestTag("btn_scan")).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasTestTag("btn_manual_input")).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("0,00", substring=true)).performTextInput("200")
        composeRule.onNode(hasText("Usar este valor", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("VALOR DETETADO", substring=true)).assertIsDisplayed()
        composeRule.onNode(hasText("TIPO DE GASTO",  substring=true)).assertIsDisplayed()
        composeRule.onNode(hasTestTag("section_people")).assertIsDisplayed()
    }

    @Test fun detail_showsCorrectExpenseData() = runTest {
        (userRepository as FakeUserRepository).setName("Test")
        expenseRepository.saveExpense(AndroidTestFixtures.expense(
            name="Churrasco Premium", totalAmount=Money(40_000), perPersonAmount=Money(10_000), people=4
        ))
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Ver tudo", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Churrasco Premium", substring=true).performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Churrasco Premium", substring=true).assertExists()
        // Assert per-person using the formatted BRL string; use onAllNodes+filter to ignore
        // backstack History nodes that may also render the same value off-screen.
        composeRule.onAllNodes(hasText("R$ 100,00", substring=true))
            .filterToOne(isRoot())
            .assertExists()
    }

    @Test fun history_emptyState_displayed() {
        (userRepository as FakeUserRepository).setName("Test")
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Ver tudo", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Sem despesas ainda", substring=true)).assertIsDisplayed()
    }

    @Test fun detail_backFromHistory_backFromDetail_toHome() = runTest {
        (userRepository as FakeUserRepository).setName("Test")
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Multi-back"))
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Ver tudo", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Multi-back", substring=true).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Detalhes", substring=true)).assertIsDisplayed()
        composeRule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
        composeRule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
        composeRule.onNode(hasText("TOTAL COMPARTILHADO", substring=true)).assertIsDisplayed()
    }
}
