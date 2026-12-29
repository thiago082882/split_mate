package com.splitmate.presentation.util

import com.splitmate.domain.model.Money
import kotlin.math.abs

fun Money.toBRL(): String {
    val sign = if (cents < 0) "-" else ""
    val absolute = abs(cents)
    val reais = (absolute / 100).toString().reversed().chunked(3).joinToString(".").reversed()
    return "R$ $sign$reais,${(absolute % 100).toString().padStart(2, '0')}"
}
