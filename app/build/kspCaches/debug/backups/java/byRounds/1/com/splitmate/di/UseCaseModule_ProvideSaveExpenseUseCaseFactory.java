package com.splitmate.di;

import com.splitmate.application.usecase.SaveExpenseUseCase;
import com.splitmate.domain.repository.ExpenseRepository;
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
public final class UseCaseModule_ProvideSaveExpenseUseCaseFactory implements Factory<SaveExpenseUseCase> {
  private final Provider<ExpenseRepository> repositoryProvider;

  public UseCaseModule_ProvideSaveExpenseUseCaseFactory(
      Provider<ExpenseRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SaveExpenseUseCase get() {
    return provideSaveExpenseUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideSaveExpenseUseCaseFactory create(
      Provider<ExpenseRepository> repositoryProvider) {
    return new UseCaseModule_ProvideSaveExpenseUseCaseFactory(repositoryProvider);
  }

  public static SaveExpenseUseCase provideSaveExpenseUseCase(ExpenseRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideSaveExpenseUseCase(repository));
  }
}
