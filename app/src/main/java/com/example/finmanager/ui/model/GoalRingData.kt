package com.example.finmanager.ui.model

import com.example.finmanager.domain.enum.CategoryEnum
import java.math.BigDecimal

data class CategoryGoalSlice(
    val category: CategoryEnum,
    val amount: BigDecimal,
    val fraction: Float,
)

data class GoalRingData(
    val totalAmount: BigDecimal,
    val goalAmount: BigDecimal,
    val remainingAmount: BigDecimal,
    val remainingFraction: Float,
    val slices: List<CategoryGoalSlice>,
)

