package com.splitmate.presentation.detail

import com.splitmate.domain.model.Money
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.splitmate.MainActivity
import com.splitmate.data.local.SplitMateDatabase
import com.splitmate.di.FakeUserRepository
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.domain.repository.ExpenseRepository
import com.splitmate.domain.repository.UserRepository
import com.splitmate.util.AndroidTestFixtures
import dagger.hilt.android.testing.*
import kotlinx.coroutines.test.runTest
import org.junit.*
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest @RunWith(AndroidJUnit4::class)
class DetailScreenTest {
    @get:Rule(order=0) val hiltRule    = HiltAndroidRule(this)
    @get:Rule(order=1) val composeRule = createAndroidComposeRule<MainActivity>()
    @Inject lateinit var userRepository:    UserRepository
    @Inject lateinit var expenseRepository: ExpenseRepository
    @Inject lateinit var db: SplitMateDatabase

    @Before fun setUp() { hiltRule.inject(); (userRepository as FakeUserRepository).setName("Pedro") }
    @After  fun tearDown() { db.close() }

    private fun goToDetail(name: String) {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Ver tudo", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText(name, substring=true).performClick()
        composeRule.waitForIdle()
    }

    @Test fun titleIsDisplayed() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Sushi"))
        goToDetail("Sushi")
        composeRule.onNode(hasText("Detalhes", substring=true)).assertIsDisplayed()
    }
    @Test fun showsExpenseName() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Festa Junina"))
        goToDetail("Festa Junina")
        composeRule.onNodeWithText("Festa Junina", substring=true).assertExists()
    }
    @Test fun showsPerPersonAmount() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Rodízio", perPersonAmount=Money(7_500)))
        goToDetail("Rodízio")
        composeRule.onNodeWithText("R$ 75,00", substring=true).assertExists()
    }
    @Test fun showsBreakdownSection() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Bar"))
        goToDetail("Bar")
        composeRule.onNode(hasText("Resumo da divisão", substring=true)).assertIsDisplayed()
    }
    @Test fun showsCategoryLabel() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Viagem SP", category=ExpenseCategory.TRAVEL))
        goToDetail("Viagem SP")
        composeRule.onNodeWithText("Viagem", substring=true).assertExists()
    }
    @Test fun showsPeopleCount() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Almoço", people=4, perPersonAmount=Money(5_000)))
        goToDetail("Almoço")
        composeRule.onNodeWithText("4", substring=true).assertExists()
    }
    @Test fun showsYourShareLabel() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Aniversário"))
        goToDetail("Aniversário")
        composeRule.onNode(hasText("SUA PARTE", substring=true)).assertIsDisplayed()
    }
    @Test fun showsShareButton() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Churrasqueira"))
        goToDetail("Churrasqueira")
        composeRule.onNode(hasText("Compartilhar despesa", substring=true)).assertExists()
    }
    @Test fun backButton_returnsToHistory() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Show"))
        goToDetail("Show")
        composeRule.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Histórico", substring=true)).assertIsDisplayed()
    }
    @Test fun showsTotalPaidRow() = runTest {
        expenseRepository.saveExpense(AndroidTestFixtures.expense(name="Pizza"))
        goToDetail("Pizza")
        composeRule.onNode(hasText("Total pago", substring=true)).assertIsDisplayed()
    }
}
