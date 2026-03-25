package com.example.finmanager.domain.entities

import com.example.finmanager.domain.enum.CategoryEnum
import java.math.BigDecimal

data class InvestmentEntity(
    val id: Long,
    val institutionName: String,
    val amount: BigDecimal,
    val imageUrl: String,
    val category: CategoryEnum
)