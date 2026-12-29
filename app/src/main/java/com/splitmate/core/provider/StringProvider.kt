package com.splitmate.core.provider

interface StringProvider {
    fun notifActionLabel(): String
    fun expandedMessage(
        total:     String,
        people:    Int,
        tax:       Int,
        discount:  Int,
        perPerson: String
    ): String
    fun notifTitle(emoji: String, label: String): String
}
