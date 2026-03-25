package com.example.finmanager.viewmodel

import com.example.finmanager.domain.entities.InvestmentEntity
import com.example.finmanager.domain.enum.CategoryEnum
import java.math.BigDecimal

data class HomeUiState(
    val isLoading: Boolean = false,
    val items: List<InvestmentEntity> = emptyList(),
    val error: String? = null,
    val goalAmount: BigDecimal,
    val goalInput: String,
    val selectedCategory: CategoryEnum? = null,
)

