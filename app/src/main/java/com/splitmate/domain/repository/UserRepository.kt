package com.splitmate.domain.repository

import kotlinx.coroutines.flow.Flow

interface UserRepository {
    val userName: Flow<String>
    suspend fun saveUserName(name: String)
}
