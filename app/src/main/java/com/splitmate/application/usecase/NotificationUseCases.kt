package com.splitmate.application.usecase

import com.splitmate.domain.model.AppNotification
import com.splitmate.domain.repository.NotificationRepository
import kotlinx.coroutines.flow.Flow

class GetNotificationsUseCase(
    private val repository: NotificationRepository
) {
    operator fun invoke(): Flow<List<AppNotification>> = repository.getAll()
}

class GetUnreadCountUseCase(
    private val repository: NotificationRepository
) {
    operator fun invoke(): Flow<Int> = repository.getUnreadCount()
}

class SaveNotificationUseCase(
    private val repository: NotificationRepository
) {
    suspend operator fun invoke(notification: AppNotification): Long =
        repository.insert(notification)
}

class MarkNotificationReadUseCase(
    private val repository: NotificationRepository
) {
    suspend operator fun invoke(id: Long) = repository.markAsRead(id)
}

class MarkAllNotificationsReadUseCase(
    private val repository: NotificationRepository
) {
    suspend operator fun invoke() = repository.markAllAsRead()
}

class DeleteNotificationUseCase(
    private val repository: NotificationRepository
) {
    suspend operator fun invoke(id: Long) = repository.delete(id)
}

class ClearAllNotificationsUseCase(
    private val repository: NotificationRepository
) {
    suspend operator fun invoke() = repository.clearAll()
}
