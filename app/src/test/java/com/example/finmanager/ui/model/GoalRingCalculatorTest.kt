package com.example.finmanager.ui.model

import com.example.finmanager.domain.entities.InvestmentEntity
import com.example.finmanager.domain.enum.CategoryEnum
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal

class GoalRingCalculatorTest {

    @Test
    fun `calculate should keep neutral fraction when total is below goal`() {
        val items = listOf(
            investment(1, CategoryEnum.CDI, "2000"),
            investment(2, CategoryEnum.CRIPTO, "1000"),
        )

        val result = GoalRingCalculator.calculate(items, BigDecimal("10000"))

        assertEquals(BigDecimal("3000"), result.totalAmount)
        assertEquals(BigDecimal("7000"), result.remainingAmount)
        assertEquals(2, result.slices.size)
        assertTrue(result.remainingFraction in 0.69f..0.71f)
    }

    @Test
    fun `calculate should fill ring when total reaches goal`() {
        val items = listOf(
            investment(1, CategoryEnum.CDI, "7000"),
            investment(2, CategoryEnum.CDI, "3000"),
            investment(3, CategoryEnum.LCI, "5000"),
        )

        val result = GoalRingCalculator.calculate(items, BigDecimal("10000"))

        assertEquals(BigDecimal.ZERO, result.remainingAmount)
        assertEquals(2, result.slices.size)
        assertTrue(result.remainingFraction <= 0.01f)
        assertTrue(result.slices.sumOf { it.fraction.toDouble() } in 0.99..1.01)
    }

    private fun investment(id: Long, category: CategoryEnum, amount: String): InvestmentEntity {
        return InvestmentEntity(
            id = id,
            institutionName = "item$id",
            amount = BigDecimal(amount),
            imageUrl = "",
            category = category,
        )
    }
}

