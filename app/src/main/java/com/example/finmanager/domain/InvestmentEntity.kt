package com.example.finmanager.domain

import java.math.BigDecimal

data class InvestmentEntity(
    val id: Long,
    val institutionName: String,
    val amount: BigDecimal,
    val imageUrl: String,
    val category: CategoryEnum
)