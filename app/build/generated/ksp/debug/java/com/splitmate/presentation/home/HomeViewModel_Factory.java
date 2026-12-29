package com.splitmate.presentation.home;

import com.splitmate.application.usecase.GetExpensesUseCase;
import com.splitmate.application.usecase.GetTotalAmountUseCase;
import com.splitmate.application.usecase.GetUnreadCountUseCase;
import com.splitmate.application.usecase.GetUserNameUseCase;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<GetExpensesUseCase> getExpensesProvider;

  private final Provider<GetTotalAmountUseCase> getTotalAmountProvider;

  private final Provider<GetUserNameUseCase> getUserNameProvider;

  private final Provider<GetUnreadCountUseCase> getUnreadCountProvider;

  public HomeViewModel_Factory(Provider<GetExpensesUseCase> getExpensesProvider,
      Provider<GetTotalAmountUseCase> getTotalAmountProvider,
      Provider<GetUserNameUseCase> getUserNameProvider,
      Provider<GetUnreadCountUseCase> getUnreadCountProvider) {
    this.getExpensesProvider = getExpensesProvider;
    this.getTotalAmountProvider = getTotalAmountProvider;
    this.getUserNameProvider = getUserNameProvider;
    this.getUnreadCountProvider = getUnreadCountProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(getExpensesProvider.get(), getTotalAmountProvider.get(), getUserNameProvider.get(), getUnreadCountProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<GetExpensesUseCase> getExpensesProvider,
      Provider<GetTotalAmountUseCase> getTotalAmountProvider,
      Provider<GetUserNameUseCase> getUserNameProvider,
      Provider<GetUnreadCountUseCase> getUnreadCountProvider) {
    return new HomeViewModel_Factory(getExpensesProvider, getTotalAmountProvider, getUserNameProvider, getUnreadCountProvider);
  }

  public static HomeViewModel newInstance(GetExpensesUseCase getExpenses,
      GetTotalAmountUseCase getTotalAmount, GetUserNameUseCase getUserName,
      GetUnreadCountUseCase getUnreadCount) {
    return new HomeViewModel(getExpenses, getTotalAmount, getUserName, getUnreadCount);
  }
}
