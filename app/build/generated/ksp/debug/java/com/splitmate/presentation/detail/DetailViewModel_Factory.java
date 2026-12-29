package com.splitmate.presentation.detail;

import androidx.lifecycle.SavedStateHandle;
import com.splitmate.application.usecase.DeleteExpenseUseCase;
import com.splitmate.application.usecase.GetExpenseByIdUseCase;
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
public final class DetailViewModel_Factory implements Factory<DetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<GetExpenseByIdUseCase> getByIdProvider;

  private final Provider<DeleteExpenseUseCase> deleteByIdProvider;

  public DetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetExpenseByIdUseCase> getByIdProvider,
      Provider<DeleteExpenseUseCase> deleteByIdProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.getByIdProvider = getByIdProvider;
    this.deleteByIdProvider = deleteByIdProvider;
  }

  @Override
  public DetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), getByIdProvider.get(), deleteByIdProvider.get());
  }

  public static DetailViewModel_Factory create(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetExpenseByIdUseCase> getByIdProvider,
      Provider<DeleteExpenseUseCase> deleteByIdProvider) {
    return new DetailViewModel_Factory(savedStateHandleProvider, getByIdProvider, deleteByIdProvider);
  }

  public static DetailViewModel newInstance(SavedStateHandle savedStateHandle,
      GetExpenseByIdUseCase getById, DeleteExpenseUseCase deleteById) {
    return new DetailViewModel(savedStateHandle, getById, deleteById);
  }
}
