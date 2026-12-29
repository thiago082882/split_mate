package com.splitmate.di;

import com.splitmate.application.usecase.DeleteExpenseUseCase;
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
public final class UseCaseModule_ProvideDeleteExpenseUseCaseFactory implements Factory<DeleteExpenseUseCase> {
  private final Provider<ExpenseRepository> repositoryProvider;

  public UseCaseModule_ProvideDeleteExpenseUseCaseFactory(
      Provider<ExpenseRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public DeleteExpenseUseCase get() {
    return provideDeleteExpenseUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideDeleteExpenseUseCaseFactory create(
      Provider<ExpenseRepository> repositoryProvider) {
    return new UseCaseModule_ProvideDeleteExpenseUseCaseFactory(repositoryProvider);
  }

  public static DeleteExpenseUseCase provideDeleteExpenseUseCase(ExpenseRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideDeleteExpenseUseCase(repository));
  }
}
