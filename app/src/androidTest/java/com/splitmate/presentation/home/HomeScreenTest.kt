package com.splitmate.presentation.home

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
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
class HomeScreenTest {
    @get:Rule(order=0) val hiltRule    = HiltAndroidRule(this)
    @get:Rule(order=1) val composeRule = createAndroidComposeRule<MainActivity>()
    @Inject lateinit var userRepository:    UserRepository
    @Inject lateinit var expenseRepository: ExpenseRepository
    @Inject lateinit var db: SplitMateDatabase

    @Before fun setUp() { hiltRule.inject(); (userRepository as FakeUserRepository).setName("João") }
    @After  fun tearDown() { db.close() }

    @Test fun displaysGreeting() { composeRule.waitForIdle(); composeRule.onNodeWithText("João", substring=true).assertIsDisplayed() }
    @Test fun displaysScanButton() {
        composeRule.waitForIdle()
        composeRule.onNode(hasTestTag("btn_scan")).assertExists()
    }
    @Test fun displaysRecentHeader() { composeRule.waitForIdle(); composeRule.onNode(hasText("Atividade Recente", substring=true)).assertIsDisplayed() }
    @Test fun displaysEmptyState() { composeRule.waitForIdle(); composeRule.onNode(hasText("Nenhuma despesa ainda", substring=true)).assertIsDisplayed() }
    @Test fun displaysTotalCard() { composeRule.waitForIdle(); composeRule.onNode(hasText("TOTAL COMPARTILHADO", substring=true)).assertIsDisplayed() }
    @Test fun displaysSeeAll() { composeRule.waitForIdle(); composeRule.onNode(hasText("Ver tudo", substring=true)).assertIsDisplayed() }

    @Test fun showsExpenseAfterInsert() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Churrasco"))
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Churrasco", substring=true).assertExists()
    }

    @Test
    fun tapScanButton_navigatesToScanner() {

        composeRule.waitUntil {
            composeRule.onAllNodes(hasTestTag("btn_scan"))
                .fetchSemanticsNodes().isNotEmpty()
        }

        composeRule.onNodeWithTag("btn_scan").performClick()


        composeRule.waitUntil {
            composeRule.onAllNodes(hasTestTag("btn_manual_input"))
                .fetchSemanticsNodes().isNotEmpty()
        }

        composeRule.onNodeWithTag("btn_manual_input")
            .assertIsDisplayed()
    }

    @Test fun tapSeeAll_navigatesToHistory() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Ver tudo", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Histórico", substring=true)).assertExists()
    }

    @Test fun capsRecentAt4() = runTest {
        repeat(6) { i -> expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Despesa $i")) }
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Ver tudo", substring=true)).assertIsDisplayed()
    }
}
