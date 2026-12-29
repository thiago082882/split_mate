package com.splitmate.domain.repository

/** Executa o bloco de forma atômica: ou todas as escritas acontecem, ou nenhuma. */
interface TransactionRunner {
    suspend fun <T> run(block: suspend () -> T): T
}
