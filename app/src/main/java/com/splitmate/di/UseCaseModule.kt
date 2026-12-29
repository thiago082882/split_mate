package com.splitmate.di

import com.splitmate.domain.repository.TransactionRunner
import com.splitmate.application.usecase.SaveSplitUseCase
import com.splitmate.domain.repository.ExpenseRepository
import com.splitmate.domain.repository.NotificationRepository
import com.splitmate.domain.repository.UserRepository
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
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Composição dos casos de uso, para que o Domain não conheça o framework de DI.
 * Sem escopo: não guardam estado, então cada consumidor recebe uma instância própria.
 */
@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideGetExpensesUseCase(repository: ExpenseRepository): GetExpensesUseCase =
        GetExpensesUseCase(repository)

    @Provides
    fun provideSaveExpenseUseCase(repository: ExpenseRepository): SaveExpenseUseCase =
        SaveExpenseUseCase(repository)

    @Provides
    fun provideDeleteExpenseUseCase(repository: ExpenseRepository): DeleteExpenseUseCase =
        DeleteExpenseUseCase(repository)

    @Provides
    fun provideGetTotalAmountUseCase(repository: ExpenseRepository): GetTotalAmountUseCase =
        GetTotalAmountUseCase(repository)

    @Provides
    fun provideGetExpenseByIdUseCase(repository: ExpenseRepository): GetExpenseByIdUseCase =
        GetExpenseByIdUseCase(repository)

    @Provides
    fun provideGetUserNameUseCase(repository: UserRepository): GetUserNameUseCase =
        GetUserNameUseCase(repository)

    @Provides
    fun provideSaveUserNameUseCase(repository: UserRepository): SaveUserNameUseCase =
        SaveUserNameUseCase(repository)

    @Provides
    fun provideGetNotificationsUseCase(repository: NotificationRepository): GetNotificationsUseCase =
        GetNotificationsUseCase(repository)

    @Provides
    fun provideGetUnreadCountUseCase(repository: NotificationRepository): GetUnreadCountUseCase =
        GetUnreadCountUseCase(repository)

    @Provides
    fun provideSaveNotificationUseCase(repository: NotificationRepository): SaveNotificationUseCase =
        SaveNotificationUseCase(repository)

    @Provides
    fun provideMarkNotificationReadUseCase(repository: NotificationRepository): MarkNotificationReadUseCase =
        MarkNotificationReadUseCase(repository)

    @Provides
    fun provideMarkAllNotificationsReadUseCase(repository: NotificationRepository): MarkAllNotificationsReadUseCase =
        MarkAllNotificationsReadUseCase(repository)

    @Provides
    fun provideDeleteNotificationUseCase(repository: NotificationRepository): DeleteNotificationUseCase =
        DeleteNotificationUseCase(repository)

    @Provides
    fun provideClearAllNotificationsUseCase(repository: NotificationRepository): ClearAllNotificationsUseCase =
        ClearAllNotificationsUseCase(repository)

    @Provides
    fun provideSaveSplitUseCase(
        expenses: ExpenseRepository,
        notifications: NotificationRepository,
        transaction: TransactionRunner
    ): SaveSplitUseCase =
        SaveSplitUseCase(expenses, notifications, transaction)
}
