package com.splitmate.domain.model

/** Identificador estável: o `name` é gravado no banco. Textos e ícones ficam na Presentation. */
enum class ExpenseCategory {
    FOOD,
    BAR,
    TRANSPORT,
    TRAVEL,
    SHOPPING,
    HOME,
    HEALTH,
    EDUCATION,
    LEISURE,
    GIFT;

    companion object
}
