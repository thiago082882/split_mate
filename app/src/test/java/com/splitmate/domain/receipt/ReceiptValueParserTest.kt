package com.splitmate.domain.receipt

import com.splitmate.domain.model.Money
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ReceiptValueParserTest {

    @Test
    fun `parseQrPayload extracts amount from Pix BR Code EMV field 54`() {
        val payload = "00020126360014BR.GOV.BCB.PIX5204000053039865406123.455802BR"
        assertEquals(Money(12_345), ReceiptValueParser.parseQrPayload(payload))
    }

    @Test
    fun `parseQrPayload parses a plain decimal value`() {
        assertEquals(Money(5_000), ReceiptValueParser.parseQrPayload("50.00"))
        assertEquals(Money(5_000), ReceiptValueParser.parseQrPayload("50,00"))
        assertEquals(Money(5_000), ReceiptValueParser.parseQrPayload("R$ 50,00"))
    }

    @Test
    fun `parseQrPayload falls back to smallest valid money-like token`() {
        val raw = "ref:9999999 total:12.90 other:1.50"
        assertEquals(Money(150), ReceiptValueParser.parseQrPayload(raw))
    }

    @Test
    fun `parseQrPayload returns null when nothing valid is found`() {
        assertNull(ReceiptValueParser.parseQrPayload("no monetary value here"))
    }

    @Test
    fun `parseQrPayload rejects out-of-range amounts`() {
        assertNull(ReceiptValueParser.parseQrPayload("0.00"))
        assertNull(ReceiptValueParser.parseQrPayload("10000.00"))
    }

    @Test
    fun `parseOcrText prioritizes lines containing total keywords`() {
        val text = """
            Item 1 .......... 10,00
            Item 2 .......... 25,50
            TOTAL A PAGAR .... 35,50
        """.trimIndent()
        assertEquals(Money(3_550), ReceiptValueParser.parseOcrText(text))
    }

    @Test
    fun `parseOcrText falls back to largest generic value when no total line exists`() {
        val text = """
            Item 1 .......... 10,00
            Item 2 .......... 25,50
        """.trimIndent()
        assertEquals(Money(2_550), ReceiptValueParser.parseOcrText(text))
    }

    @Test
    fun `parseOcrText handles thousands separator`() {
        val text = "TOTAL: R$ 1.234,56"
        assertEquals(Money(123_456), ReceiptValueParser.parseOcrText(text))
    }

    @Test
    fun `parseOcrText returns null for text with no monetary values`() {
        assertNull(ReceiptValueParser.parseOcrText("obrigado pela preferencia"))
    }
}
