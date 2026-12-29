package com.splitmate.presentation.onboarding

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.splitmate.MainActivity
import com.splitmate.di.FakeUserRepository
import com.splitmate.domain.repository.UserRepository
import dagger.hilt.android.testing.*
import org.junit.*
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest @RunWith(AndroidJUnit4::class)
class OnboardingScreenTest {
    @get:Rule(order=0) val hiltRule    = HiltAndroidRule(this)
    @get:Rule(order=1) val composeRule = createAndroidComposeRule<MainActivity>()
    @Inject lateinit var userRepository: UserRepository

    @Before fun setUp() { hiltRule.inject(); (userRepository as FakeUserRepository).setName("") }

    @Test fun titleAndSubtitle_areVisible() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Como podemos",              substring=true)).assertIsDisplayed()
        composeRule.onNode(hasText("Será usado para personalizar", substring=true)).assertIsDisplayed()
    }

    @Test fun placeholder_isVisible() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Digita o teu nome", substring=true)).assertIsDisplayed()
    }

    @Test fun confirmButton_disabledWhenNameEmpty() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Tudo pronto!", substring=true)).assertIsNotEnabled()
    }

    @Test fun confirmButton_enabledAfterTypingName() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Digita o teu nome", substring=true)).performTextInput("Lucas")
        composeRule.onNode(hasText("Tudo pronto!", substring=true)).assertIsEnabled()
    }

    @Test fun confirmButton_disabledForWhitespaceOnly() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Digita o teu nome", substring=true)).performTextInput("   ")
        composeRule.onNode(hasText("Tudo pronto!", substring=true)).assertIsNotEnabled()
    }

    @Test fun typingName_updatesFieldValue() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Digita o teu nome", substring=true)).performTextInput("Maria")
        composeRule.onNodeWithText("Maria").assertExists()
    }

    @Test fun tapConfirm_withValidName_navigatesToHome() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Digita o teu nome", substring=true)).performTextInput("Carlos")
        composeRule.onNode(hasText("Tudo pronto!", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("TOTAL COMPARTILHADO", substring=true)).assertIsDisplayed()
    }

    @Test
    fun clearName_disablesButtonAgain() {
        composeRule.waitForIdle()

        composeRule.onNode(hasText("Digita o teu nome", substring=true))
            .performTextInput("X")

        composeRule.onNode(hasText("Tudo pronto!", substring=true))
            .assertIsEnabled()


        composeRule.onNode(hasText("Digita o teu nome", substring=true))
            .performTextClearance()

        composeRule.onNode(hasText("Tudo pronto!", substring=true))
            .assertIsNotEnabled()
    }

    @Test fun tapConfirm_doesNotNavigateWithBlankName() {
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Tudo pronto!", substring=true)).performClick()
        composeRule.waitForIdle()
        composeRule.onNode(hasText("Como podemos", substring=true)).assertIsDisplayed()
    }
}
