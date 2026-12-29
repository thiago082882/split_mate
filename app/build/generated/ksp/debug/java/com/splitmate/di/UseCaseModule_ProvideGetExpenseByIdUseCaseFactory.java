package com.splitmate.di;

import com.splitmate.application.usecase.GetExpenseByIdUseCase;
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
public final class UseCaseModule_ProvideGetExpenseByIdUseCaseFactory implements Factory<GetExpenseByIdUseCase> {
  private final Provider<ExpenseRepository> repositoryProvider;

  public UseCaseModule_ProvideGetExpenseByIdUseCaseFactory(
      Provider<ExpenseRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetExpenseByIdUseCase get() {
    return provideGetExpenseByIdUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetExpenseByIdUseCaseFactory create(
      Provider<ExpenseRepository> repositoryProvider) {
    return new UseCaseModule_ProvideGetExpenseByIdUseCaseFactory(repositoryProvider);
  }

  public static GetExpenseByIdUseCase provideGetExpenseByIdUseCase(ExpenseRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetExpenseByIdUseCase(repository));
  }
}
