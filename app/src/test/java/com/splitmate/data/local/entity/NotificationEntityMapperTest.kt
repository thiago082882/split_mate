package com.splitmate.data.local.entity

import com.splitmate.domain.model.Money
import com.splitmate.util.TestFixtures
import org.junit.Assert.assertEquals
import org.junit.Test

class NotificationEntityMapperTest {

    @Test
    fun `toDomain maps all fields correctly`() {
        val entity = TestFixtures.notificationEntity(
            id            = 10L,
            expenseId     = 5L,
            categoryLabel = "Comida",
            perPersonCents     = 2_500L,
            totalAmountCents   = 10_000L,
            people        = 4,
            isRead        = true,
            timestamp     = 777L
        )

        val domain = entity.toDomain()

        assertEquals(10L, domain.id)
        assertEquals(5L, domain.expenseId)
        assertEquals("Comida", domain.categoryLabel)
        assertEquals(Money(2_500), domain.perPerson)
        assertEquals(Money(10_000), domain.totalAmount)
        assertEquals(4, domain.people)
        assertEquals(true, domain.isRead)
        assertEquals(777L, domain.timestamp)
    }

    @Test
    fun `toEntity maps all fields correctly`() {
        val domain = TestFixtures.notification(
            id            = 3L,
            expenseId     = 9L,
            categoryLabel = "Bar",
            perPerson     = Money(6_000),
            totalAmount   = Money(18_000),
            people        = 3,
            isRead        = false,
            timestamp     = 55555L
        )

        val entity = domain.toEntity()

        assertEquals(3L, entity.id)
        assertEquals(9L, entity.expenseId)
        assertEquals("Bar", entity.categoryLabel)
        assertEquals(6_000L, entity.perPersonCents)
        assertEquals(18_000L, entity.totalAmountCents)
        assertEquals(3, entity.people)
        assertEquals(false, entity.isRead)
        assertEquals(55555L, entity.timestamp)
    }

    @Test
    fun `roundtrip domain toEntity toDomain preserves all data`() {
        val original = TestFixtures.notification(id = 99L, isRead = true, people = 6)
        val roundtrip = original.toEntity().toDomain()

        assertEquals(original.id, roundtrip.id)
        assertEquals(original.isRead, roundtrip.isRead)
        assertEquals(original.people, roundtrip.people)
        assertEquals(original.totalAmount, roundtrip.totalAmount)
    }

    @Test
    fun `default isRead is false`() {
        val entity = TestFixtures.notificationEntity(isRead = false)
        assertEquals(false, entity.toDomain().isRead)
    }
}
