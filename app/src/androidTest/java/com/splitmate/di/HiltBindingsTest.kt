package com.splitmate.di

import com.splitmate.application.usecase.SaveSplitUseCase
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.splitmate.core.camera.ReceiptScanner
import com.splitmate.core.provider.StringProvider
import com.splitmate.application.usecase.ClearAllNotificationsUseCase
import com.splitmate.application.usecase.DeleteExpenseUseCase
import com.splitmate.application.usecase.DeleteNotificationUseCase
import com.splitmate.application.usecase.GetExpenseByIdUseCase
import com.splitmate.application.usecase.GetExpensesUseCase
import com.splitmate.application.usecase.GetNotificationsUseCase
import com.splitmate.application.usecase.GetTotalAmountUseCase
import com.splitmate.application.usecase.GetUnreadCountUseCase
import com.splitmate.application.usecase.GetUserNameUseCase
import com.splitmate.application.usecase.MarkAllNotificationsReadUseCase
import com.splitmate.application.usecase.MarkNotificationReadUseCase
import com.splitmate.application.usecase.SaveExpenseUseCase
import com.splitmate.application.usecase.SaveNotificationUseCase
import com.splitmate.application.usecase.SaveUserNameUseCase
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import javax.inject.Inject
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class HiltBindingsTest {

    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    @Inject lateinit var getExpensesUseCase: GetExpensesUseCase
    @Inject lateinit var saveExpenseUseCase: SaveExpenseUseCase
    @Inject lateinit var deleteExpenseUseCase: DeleteExpenseUseCase
    @Inject lateinit var getTotalAmountUseCase: GetTotalAmountUseCase
    @Inject lateinit var getExpenseByIdUseCase: GetExpenseByIdUseCase
    @Inject lateinit var getUserNameUseCase: GetUserNameUseCase
    @Inject lateinit var saveUserNameUseCase: SaveUserNameUseCase
    @Inject lateinit var getNotificationsUseCase: GetNotificationsUseCase
    @Inject lateinit var getUnreadCountUseCase: GetUnreadCountUseCase
    @Inject lateinit var saveNotificationUseCase: SaveNotificationUseCase
    @Inject lateinit var markNotificationReadUseCase: MarkNotificationReadUseCase
    @Inject lateinit var markAllNotificationsReadUseCase: MarkAllNotificationsReadUseCase
    @Inject lateinit var deleteNotificationUseCase: DeleteNotificationUseCase
    @Inject lateinit var clearAllNotificationsUseCase: ClearAllNotificationsUseCase
    @Inject lateinit var saveSplitUseCase: SaveSplitUseCase
    @Inject lateinit var stringProvider: StringProvider
    @Inject lateinit var receiptScanner: ReceiptScanner

    @Before
    fun setUp() = hiltRule.inject()

    @Test
    fun resolvesUseCasesAndPlatformBindings() {
        assertNotNull(getExpensesUseCase)
        assertNotNull(saveExpenseUseCase)
        assertNotNull(deleteExpenseUseCase)
        assertNotNull(getTotalAmountUseCase)
        assertNotNull(getExpenseByIdUseCase)
        assertNotNull(getUserNameUseCase)
        assertNotNull(saveUserNameUseCase)
        assertNotNull(getNotificationsUseCase)
        assertNotNull(getUnreadCountUseCase)
        assertNotNull(saveNotificationUseCase)
        assertNotNull(markNotificationReadUseCase)
        assertNotNull(markAllNotificationsReadUseCase)
        assertNotNull(deleteNotificationUseCase)
        assertNotNull(clearAllNotificationsUseCase)
        assertNotNull(saveSplitUseCase)
        assertNotNull(stringProvider)
        assertNotNull(receiptScanner)
    }
}
