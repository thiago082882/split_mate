package com.splitmate.domain.receipt


import com.splitmate.domain.model.Money
object ReceiptValueParser {

    private val MIN_VALID_AMOUNT = Money(1)
    private val MAX_VALID_AMOUNT = Money(999_999)

    private val OCR_MONEY_REGEX = Regex(
        """(?:R\$\s*)?(\d{1,3}(?:[.,]\d{3})*[.,]\d{2}|\d{1,5}[.,]\d{2})"""
    )
    private val TOTAL_KEYWORDS = listOf(
        "total", "valor", "cobrado", "pagar", "pago",
        "subtotal", "vl total", "a pagar", "amount due"
    )
    private val PIX_AMOUNT_REGEX = Regex("""54(\d{2})(\d+(?:\.\d{2})?)""")
    private val GENERIC_MONEY_REGEX = Regex("""\d+[.,]\d{2}""")

    fun parseQrPayload(raw: String): Money? {
        parsePixAmount(raw)?.let { return it }

        val normalized = raw.trim().replace("R$", "").replace(" ", "").replace(",", ".")
        Money.parse(normalized)?.takeIf { it.isValidAmount() }?.let { return it }

        return GENERIC_MONEY_REGEX.findAll(raw)
            .mapNotNull { Money.parse(it.value.replace(",", ".")) }
            .filter { it.isValidAmount() }
            .sorted()
            .firstOrNull()
    }

    fun parseOcrText(text: String): Money? {
        val priorityAmounts = mutableListOf<Money>()
        val genericAmounts = mutableListOf<Money>()

        for (line in text.lines()) {
            val isTotalLine = TOTAL_KEYWORDS.any { line.lowercase().contains(it) }
            for (match in OCR_MONEY_REGEX.findAll(line)) {
                val amount = parseMoneyToken(match.value)?.takeIf { it.isValidAmount() } ?: continue
                if (isTotalLine) priorityAmounts.add(amount) else genericAmounts.add(amount)
            }
        }
        return priorityAmounts.maxOrNull() ?: genericAmounts.maxOrNull()
    }

    private fun parsePixAmount(raw: String): Money? =
        PIX_AMOUNT_REGEX.find(raw)?.let { match ->
            val declaredSize = match.groupValues[1].toIntOrNull() ?: return null
            Money.parse(match.groupValues[2].take(declaredSize))
        }?.takeIf { it.isValidAmount() }

    private fun parseMoneyToken(raw: String): Money? {
        val token = raw.replace(Regex("""R\$\s*"""), "").trim()
        if (token.isEmpty()) return null

        val lastComma = token.lastIndexOf(',')
        val lastDot = token.lastIndexOf('.')
        return when {
            lastComma > lastDot -> Money.parse(token.replace(".", "").replace(",", "."))
            lastDot > lastComma -> Money.parse(token.replace(",", ""))
            else -> Money.parse(token)
        }
    }

    private fun Money.isValidAmount(): Boolean = this in MIN_VALID_AMOUNT..MAX_VALID_AMOUNT
}
