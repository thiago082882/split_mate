package com.splitmate.presentation.notifications

import com.splitmate.domain.model.Money
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.splitmate.MainActivity
import com.splitmate.data.local.SplitMateDatabase
import com.splitmate.di.FakeUserRepository
import com.splitmate.domain.repository.NotificationRepository
import com.splitmate.domain.repository.UserRepository
import com.splitmate.util.AndroidTestFixtures
import dagger.hilt.android.testing.*
import kotlinx.coroutines.test.runTest
import org.junit.*
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest @RunWith(AndroidJUnit4::class)
class NotificationsScreenTest {
    @get:Rule(order=0) val hiltRule    = HiltAndroidRule(this)
    @get:Rule(order=1) val composeRule = createAndroidComposeRule<MainActivity>()
    @Inject lateinit var userRepository:         UserRepository
    @Inject lateinit var notificationRepository: NotificationRepository
    @Inject lateinit var db: SplitMateDatabase

    @Before fun setUp() { hiltRule.inject(); (userRepository as FakeUserRepository).setName("Lara") }
    @After  fun tearDown() { db.close() }

    private fun goToNotifications() {
        composeRule.waitForIdle()
        composeRule.onNode(hasTestTag("btn_notifications")).performClick()
        composeRule.waitForIdle()
    }

    @Test fun titleIsDisplayed() {
        goToNotifications()
        composeRule.onNode(hasText("Notificações", substring=true)).assertIsDisplayed()
    }

    @Test fun showsEmptyState() {
        goToNotifications()
        composeRule.onNode(hasText("Nenhuma atualização", substring=true)).assertIsDisplayed()
    }

    @Test fun emptySubtitle_isVisible() {
        goToNotifications()
        composeRule.onNode(hasText("As divisões e cobranças aparecerão aqui", substring=true)).assertIsDisplayed()
    }

    @Test fun showsItemAfterInsert() = runTest {
        notificationRepository.insert(AndroidTestFixtures.notification(categoryLabel="Comida"))
        goToNotifications()
        composeRule.onNodeWithText("Comida", substring=true).assertExists()
    }

    @Test fun showsYouOweText() = runTest {
        notificationRepository.insert(AndroidTestFixtures.notification(categoryLabel="Bar", perPerson=Money(6_000)))
        goToNotifications()
        composeRule.onNode(hasText("Você deve", substring=true)).assertExists()
    }

    @Test fun showsPayButton() = runTest {
        notificationRepository.insert(AndroidTestFixtures.notification(categoryLabel="Transporte"))
        goToNotifications()
        composeRule.onNodeWithText("Pagar", substring=true).assertExists()
    }

    @Test fun showsMultipleItems() = runTest {
        notificationRepository.insert(AndroidTestFixtures.notification(categoryLabel="Comida"))
        notificationRepository.insert(AndroidTestFixtures.notification(categoryLabel="Bar"))
        notificationRepository.insert(AndroidTestFixtures.notification(categoryLabel="Viagem"))
        goToNotifications()
        composeRule.onNodeWithText("Comida",  substring=true).assertExists()
        composeRule.onNodeWithText("Bar",     substring=true).assertExists()
        composeRule.onNodeWithText("Viagem",  substring=true).assertExists()
    }

    @Test
    fun sectionTodayHeader_visibleWhenHasItems() = runTest {
        notificationRepository.insert(AndroidTestFixtures.notification())
        goToNotifications()

        composeRule.onNodeWithTag("section_today")
            .assertIsDisplayed()
    }

    @Test fun showsTotalAmount() = runTest {
        notificationRepository.insert(AndroidTestFixtures.notification(totalAmount=Money(20_000), perPerson=Money(10_000)))
        goToNotifications()
        composeRule.onNodeWithText("200", substring=true).assertExists()
    }
}
