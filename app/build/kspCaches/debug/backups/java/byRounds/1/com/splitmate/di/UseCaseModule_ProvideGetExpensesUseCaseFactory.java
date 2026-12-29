package com.splitmate.di;

import com.splitmate.application.usecase.GetExpensesUseCase;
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
public final class UseCaseModule_ProvideGetExpensesUseCaseFactory implements Factory<GetExpensesUseCase> {
  private final Provider<ExpenseRepository> repositoryProvider;

  public UseCaseModule_ProvideGetExpensesUseCaseFactory(
      Provider<ExpenseRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetExpensesUseCase get() {
    return provideGetExpensesUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetExpensesUseCaseFactory create(
      Provider<ExpenseRepository> repositoryProvider) {
    return new UseCaseModule_ProvideGetExpensesUseCaseFactory(repositoryProvider);
  }

  public static GetExpensesUseCase provideGetExpensesUseCase(ExpenseRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetExpensesUseCase(repository));
  }
}
