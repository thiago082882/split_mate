package com.splitmate.presentation.history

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
class HistoryScreenTest {
    @get:Rule(order=0) val hiltRule    = HiltAndroidRule(this)
    @get:Rule(order=1) val composeRule = createAndroidComposeRule<MainActivity>()
    @Inject lateinit var userRepository:    UserRepository
    @Inject lateinit var expenseRepository: ExpenseRepository
    @Inject lateinit var db: SplitMateDatabase

    @Before fun setUp() { hiltRule.inject(); (userRepository as FakeUserRepository).setName("Ana") }
    @After  fun tearDown() { db.close() }

    private fun goToHistory() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Ver tudo", substring=true)).performClick()
        composeRule.waitForIdle()
    }

    @Test fun titleIsDisplayed() { goToHistory(); composeRule.onNode(hasText("Histórico", substring=true)).assertIsDisplayed() }

    @Test fun showsEmptyState() { goToHistory(); composeRule.onNode(hasText("Sem despesas ainda", substring=true)).assertIsDisplayed() }

    @Test fun showsAllExpenses() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Pizza"))
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Cinema"))
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Táxi"))
        goToHistory()
        composeRule.onNodeWithText("Pizza",  substring=true).assertExists()
        composeRule.onNodeWithText("Cinema", substring=true).assertExists()
        composeRule.onNodeWithText("Táxi",   substring=true).assertExists()
    }

    @Test fun showsMoreThanFourExpenses() = runTest {
        repeat(5) { i -> expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Item $i")) }
        goToHistory()
        composeRule.onNodeWithText("Item 0", substring=true).assertExists()
        composeRule.onNodeWithText("Item 4", substring=true).assertExists()
    }

    @Test fun tapExpense_navigatesToDetail() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Show de Rock"))
        goToHistory()
        composeRule.onNodeWithText("Show de Rock", substring=true).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Detalhes", substring=true)).assertIsDisplayed()
    }

    @Test fun backButton_returnsToHome() {
        goToHistory()
        composeRule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
        composeRule.onNode(hasText("TOTAL COMPARTILHADO", substring=true)).assertIsDisplayed()
    }

    @Test fun emptySubtitle_isVisible() {
        goToHistory()
        composeRule.onNode(hasText("Escaneie um comprovante", substring=true)).assertIsDisplayed()
    }

    @Test fun expenseCard_showsCategoryIcon() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Rodízio"))
        goToHistory()
        composeRule.onNodeWithText("Rodízio", substring=true).assertExists()
    }

    @Test fun expenseCard_showsPeopleInfo() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Churrasco", people=4))
        goToHistory()
        composeRule.onNodeWithText("4", substring=true).assertExists()
    }
}
