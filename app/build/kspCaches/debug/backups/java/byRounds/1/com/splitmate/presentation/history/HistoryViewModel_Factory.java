package com.splitmate.presentation.history;

import com.splitmate.application.usecase.GetExpensesUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class HistoryViewModel_Factory implements Factory<HistoryViewModel> {
  private final Provider<GetExpensesUseCase> getExpensesProvider;

  public HistoryViewModel_Factory(Provider<GetExpensesUseCase> getExpensesProvider) {
    this.getExpensesProvider = getExpensesProvider;
  }

  @Override
  public HistoryViewModel get() {
    return newInstance(getExpensesProvider.get());
  }

  public static HistoryViewModel_Factory create(Provider<GetExpensesUseCase> getExpensesProvider) {
    return new HistoryViewModel_Factory(getExpensesProvider);
  }

  public static HistoryViewModel newInstance(GetExpensesUseCase getExpenses) {
    return new HistoryViewModel(getExpenses);
  }
}
