package com.splitmate.data.preferences;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class UserRepositoryImpl_Factory implements Factory<UserRepositoryImpl> {
  private final Provider<UserPreferences> dataStoreProvider;

  public UserRepositoryImpl_Factory(Provider<UserPreferences> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public UserRepositoryImpl get() {
    return newInstance(dataStoreProvider.get());
  }

  public static UserRepositoryImpl_Factory create(Provider<UserPreferences> dataStoreProvider) {
    return new UserRepositoryImpl_Factory(dataStoreProvider);
  }

  public static UserRepositoryImpl newInstance(UserPreferences dataStore) {
    return new UserRepositoryImpl(dataStore);
  }
}
