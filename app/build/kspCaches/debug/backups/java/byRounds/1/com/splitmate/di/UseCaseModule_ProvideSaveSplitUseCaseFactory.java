package com.splitmate.di;

import com.splitmate.application.usecase.SaveSplitUseCase;
import com.splitmate.domain.repository.ExpenseRepository;
import com.splitmate.domain.repository.NotificationRepository;
import com.splitmate.domain.repository.TransactionRunner;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class UseCaseModule_ProvideSaveSplitUseCaseFactory implements Factory<SaveSplitUseCase> {
  private final Provider<ExpenseRepository> expensesProvider;

  private final Provider<NotificationRepository> notificationsProvider;

  private final Provider<TransactionRunner> transactionProvider;

  public UseCaseModule_ProvideSaveSplitUseCaseFactory(Provider<ExpenseRepository> expensesProvider,
      Provider<NotificationRepository> notificationsProvider,
      Provider<TransactionRunner> transactionProvider) {
    this.expensesProvider = expensesProvider;
    this.notificationsProvider = notificationsProvider;
    this.transactionProvider = transactionProvider;
  }

  @Override
  public SaveSplitUseCase get() {
    return provideSaveSplitUseCase(expensesProvider.get(), notificationsProvider.get(), transactionProvider.get());
  }

  public static UseCaseModule_ProvideSaveSplitUseCaseFactory create(
      Provider<ExpenseRepository> expensesProvider,
      Provider<NotificationRepository> notificationsProvider,
      Provider<TransactionRunner> transactionProvider) {
    return new UseCaseModule_ProvideSaveSplitUseCaseFactory(expensesProvider, notificationsProvider, transactionProvider);
  }

  public static SaveSplitUseCase provideSaveSplitUseCase(ExpenseRepository expenses,
      NotificationRepository notifications, TransactionRunner transaction) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideSaveSplitUseCase(expenses, notifications, transaction));
  }
}
