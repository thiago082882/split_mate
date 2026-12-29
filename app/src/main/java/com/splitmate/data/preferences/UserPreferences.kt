package com.splitmate.data.preferences

import kotlinx.coroutines.flow.Flow
interface UserPreferences {
    val userName: Flow<String>
    suspend fun saveUserName(name: String)
}
