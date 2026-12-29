package com.splitmate.domain.repository

import com.splitmate.domain.model.AppNotification
import kotlinx.coroutines.flow.Flow
interface NotificationRepository {
    fun getAll(): Flow<List<AppNotification>>
    fun getUnreadCount(): Flow<Int>
    suspend fun insert(notification: AppNotification): Long
    suspend fun markAsRead(id: Long)
    suspend fun markAllAsRead()
    suspend fun delete(id: Long)
    suspend fun clearAll()
}
