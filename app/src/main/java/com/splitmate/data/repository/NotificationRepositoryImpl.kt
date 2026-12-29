package com.splitmate.data.repository

import com.splitmate.data.local.dao.NotificationDao
import com.splitmate.data.local.entity.toDomain
import com.splitmate.data.local.entity.toEntity
import com.splitmate.domain.model.AppNotification
import com.splitmate.domain.repository.NotificationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationRepositoryImpl @Inject constructor(
    private val dao: NotificationDao
) : NotificationRepository {

    override fun getAll(): Flow<List<AppNotification>> =
        dao.getAll().map { list -> list.map { it.toDomain() } }

    override fun getUnreadCount(): Flow<Int> =
        dao.getUnreadCount()

    override suspend fun insert(notification: AppNotification): Long =
        dao.insert(notification.toEntity())

    override suspend fun markAsRead(id: Long) =
        dao.markAsRead(id)

    override suspend fun markAllAsRead() =
        dao.markAllAsRead()

    override suspend fun delete(id: Long) =
        dao.delete(id)

    override suspend fun clearAll() =
        dao.clearAll()
}
