package com.example.finmanager.ui.model

import com.example.finmanager.domain.entities.InvestmentEntity
import java.math.BigDecimal
import java.math.RoundingMode

object GoalRingCalculator {
    private const val DIVISION_SCALE = 8

    fun calculate(items: List<InvestmentEntity>, goalAmount: BigDecimal): GoalRingData {
        val normalizedGoal = if (goalAmount > BigDecimal.ZERO) goalAmount else BigDecimal.ONE

        val amountByCategory = items
            .groupBy { it.category }
            .mapValues { (_, categoryItems) ->
                categoryItems.fold(BigDecimal.ZERO) { acc, item -> acc.add(item.amount) }
            }
            .filterValues { it > BigDecimal.ZERO }

        val total = amountByCategory.values.fold(BigDecimal.ZERO) { acc, amount -> acc.add(amount) }

        if (total <= BigDecimal.ZERO) {
            return GoalRingData(
                totalAmount = BigDecimal.ZERO,
                goalAmount = normalizedGoal,
                remainingAmount = normalizedGoal,
                remainingFraction = 1f,
                slices = emptyList(),
            )
        }

        val goalReached = total >= normalizedGoal
        val denominator = if (goalReached) total else normalizedGoal

        val slices = amountByCategory
            .entries
            .sortedByDescending { it.value }
            .map { (category, amount) ->
                val fraction = amount
                    .divide(denominator, DIVISION_SCALE, RoundingMode.HALF_UP)
                    .toFloat()
                    .coerceIn(0f, 1f)

                CategoryGoalSlice(
                    category = category,
                    amount = amount,
                    fraction = fraction,
                )
            }

        val paintedFraction = slices.sumOf { it.fraction.toDouble() }.toFloat().coerceIn(0f, 1f)
        val remainingAmount = normalizedGoal.subtract(total).max(BigDecimal.ZERO)

        return GoalRingData(
            totalAmount = total,
            goalAmount = normalizedGoal,
            remainingAmount = remainingAmount,
            remainingFraction = (1f - paintedFraction).coerceAtLeast(0f),
            slices = slices,
        )
    }
}

