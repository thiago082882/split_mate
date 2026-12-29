package com.splitmate.di;

import com.splitmate.application.usecase.GetTotalAmountUseCase;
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
public final class UseCaseModule_ProvideGetTotalAmountUseCaseFactory implements Factory<GetTotalAmountUseCase> {
  private final Provider<ExpenseRepository> repositoryProvider;

  public UseCaseModule_ProvideGetTotalAmountUseCaseFactory(
      Provider<ExpenseRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetTotalAmountUseCase get() {
    return provideGetTotalAmountUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetTotalAmountUseCaseFactory create(
      Provider<ExpenseRepository> repositoryProvider) {
    return new UseCaseModule_ProvideGetTotalAmountUseCaseFactory(repositoryProvider);
  }

  public static GetTotalAmountUseCase provideGetTotalAmountUseCase(ExpenseRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetTotalAmountUseCase(repository));
  }
}
