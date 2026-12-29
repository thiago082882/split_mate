package com.splitmate.domain.model

import java.math.BigDecimal
import java.math.RoundingMode

/** Valor em reais guardado em centavos inteiros. Arredondamento sempre HALF_UP. */
data class Money(val cents: Long) : Comparable<Money> {

    override fun compareTo(other: Money): Int = cents.compareTo(other.cents)

    /** Aplica taxa e depois desconto, arredondando uma única vez, no final. */
    fun adjustedBy(taxPercent: Int, discountPercent: Int): Money =
        Money(
            BigDecimal.valueOf(cents)
                .multiply(BigDecimal.valueOf(100L + taxPercent))
                .multiply(BigDecimal.valueOf(100L - discountPercent))
                .movePointLeft(4)
                .setScale(0, RoundingMode.HALF_UP)
                .longValueExact()
        )

    /** Divide sem perder centavos: os que sobram vão, um a um, para as primeiras partes. */
    fun split(people: Int): List<Money> {
        require(people > 0) { "people must be positive" }
        require(cents >= 0) { "cannot split a negative amount" }
        val base = cents / people
        val remainder = cents % people
        return List(people) { index -> Money(if (index < remainder) base + 1 else base) }
    }

    /** Parte exibida como "por pessoa": a maior delas, para a soma cobrada cobrir o total. */
    fun largestShare(people: Int): Money = if (people > 0) split(people).first() else ZERO

    companion object {
        val ZERO = Money(0)

        private val DECIMAL = Regex("""\d{1,12}(\.\d*)?|\.\d+""")

        /** Lê um número com ponto decimal, como "1234.56". Devolve null se não for válido. */
        fun parse(text: String): Money? =
            text.takeIf(DECIMAL::matches)?.let {
                Money(BigDecimal(it).setScale(2, RoundingMode.HALF_UP).unscaledValue().toLong())
            }
    }
}
