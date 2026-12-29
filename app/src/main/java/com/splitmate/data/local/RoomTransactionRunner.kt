package com.splitmate.data.local

import androidx.room.withTransaction
import com.splitmate.domain.repository.TransactionRunner
import javax.inject.Inject

class RoomTransactionRunner @Inject constructor(
    private val database: SplitMateDatabase
) : TransactionRunner {

    override suspend fun <T> run(block: suspend () -> T): T =
        database.withTransaction { block() }
}
