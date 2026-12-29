package com.splitmate.data.repository;

import com.splitmate.data.local.dao.NotificationDao;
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
public final class NotificationRepositoryImpl_Factory implements Factory<NotificationRepositoryImpl> {
  private final Provider<NotificationDao> daoProvider;

  public NotificationRepositoryImpl_Factory(Provider<NotificationDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public NotificationRepositoryImpl get() {
    return newInstance(daoProvider.get());
  }

  public static NotificationRepositoryImpl_Factory create(Provider<NotificationDao> daoProvider) {
    return new NotificationRepositoryImpl_Factory(daoProvider);
  }

  public static NotificationRepositoryImpl newInstance(NotificationDao dao) {
    return new NotificationRepositoryImpl(dao);
  }
}
