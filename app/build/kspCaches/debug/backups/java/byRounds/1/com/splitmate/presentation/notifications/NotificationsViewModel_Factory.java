package com.splitmate.presentation.notifications;

import com.splitmate.application.usecase.ClearAllNotificationsUseCase;
import com.splitmate.application.usecase.DeleteNotificationUseCase;
import com.splitmate.application.usecase.GetNotificationsUseCase;
import com.splitmate.application.usecase.MarkAllNotificationsReadUseCase;
import com.splitmate.application.usecase.MarkNotificationReadUseCase;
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
public final class NotificationsViewModel_Factory implements Factory<NotificationsViewModel> {
  private final Provider<GetNotificationsUseCase> getNotificationsProvider;

  private final Provider<MarkNotificationReadUseCase> markReadProvider;

  private final Provider<MarkAllNotificationsReadUseCase> markAllReadProvider;

  private final Provider<DeleteNotificationUseCase> deleteNotificationProvider;

  private final Provider<ClearAllNotificationsUseCase> clearAllProvider;

  public NotificationsViewModel_Factory(Provider<GetNotificationsUseCase> getNotificationsProvider,
      Provider<MarkNotificationReadUseCase> markReadProvider,
      Provider<MarkAllNotificationsReadUseCase> markAllReadProvider,
      Provider<DeleteNotificationUseCase> deleteNotificationProvider,
      Provider<ClearAllNotificationsUseCase> clearAllProvider) {
    this.getNotificationsProvider = getNotificationsProvider;
    this.markReadProvider = markReadProvider;
    this.markAllReadProvider = markAllReadProvider;
    this.deleteNotificationProvider = deleteNotificationProvider;
    this.clearAllProvider = clearAllProvider;
  }

  @Override
  public NotificationsViewModel get() {
    return newInstance(getNotificationsProvider.get(), markReadProvider.get(), markAllReadProvider.get(), deleteNotificationProvider.get(), clearAllProvider.get());
  }

  public static NotificationsViewModel_Factory create(
      Provider<GetNotificationsUseCase> getNotificationsProvider,
      Provider<MarkNotificationReadUseCase> markReadProvider,
      Provider<MarkAllNotificationsReadUseCase> markAllReadProvider,
      Provider<DeleteNotificationUseCase> deleteNotificationProvider,
      Provider<ClearAllNotificationsUseCase> clearAllProvider) {
    return new NotificationsViewModel_Factory(getNotificationsProvider, markReadProvider, markAllReadProvider, deleteNotificationProvider, clearAllProvider);
  }

  public static NotificationsViewModel newInstance(GetNotificationsUseCase getNotifications,
      MarkNotificationReadUseCase markRead, MarkAllNotificationsReadUseCase markAllRead,
      DeleteNotificationUseCase deleteNotification, ClearAllNotificationsUseCase clearAll) {
    return new NotificationsViewModel(getNotifications, markRead, markAllRead, deleteNotification, clearAll);
  }
}
