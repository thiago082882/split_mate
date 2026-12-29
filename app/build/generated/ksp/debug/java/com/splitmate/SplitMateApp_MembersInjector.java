package com.splitmate;

import com.splitmate.core.notifications.NotificationHelper;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class SplitMateApp_MembersInjector implements MembersInjector<SplitMateApp> {
  private final Provider<NotificationHelper> notificationHelperProvider;

  public SplitMateApp_MembersInjector(Provider<NotificationHelper> notificationHelperProvider) {
    this.notificationHelperProvider = notificationHelperProvider;
  }

  public static MembersInjector<SplitMateApp> create(
      Provider<NotificationHelper> notificationHelperProvider) {
    return new SplitMateApp_MembersInjector(notificationHelperProvider);
  }

  @Override
  public void injectMembers(SplitMateApp instance) {
    injectNotificationHelper(instance, notificationHelperProvider.get());
  }

  @InjectedFieldSignature("com.splitmate.SplitMateApp.notificationHelper")
  public static void injectNotificationHelper(SplitMateApp instance,
      NotificationHelper notificationHelper) {
    instance.notificationHelper = notificationHelper;
  }
}
