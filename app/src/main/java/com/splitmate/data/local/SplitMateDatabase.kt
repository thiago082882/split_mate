package com.splitmate.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.splitmate.data.local.dao.ExpenseDao
import com.splitmate.data.local.dao.NotificationDao
import com.splitmate.data.local.entity.ExpenseEntity
import com.splitmate.data.local.entity.NotificationEntity

@Database(
    entities     = [ExpenseEntity::class, NotificationEntity::class],
    version      = 2,
    exportSchema = true
)
abstract class SplitMateDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun notificationDao(): NotificationDao

    companion object {
        const val DATABASE_NAME = "splitmate.db"
    }
}
