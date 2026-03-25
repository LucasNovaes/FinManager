package com.example.finmanager.viewmodel

import com.example.finmanager.domain.CategoryEnum
import com.example.finmanager.domain.InvestmentEntity
import java.math.BigDecimal

data class HomeUiState(
    val isLoading: Boolean = false,
    val items: List<InvestmentEntity> = emptyList(),
    val error: String? = null,
    val goalAmount: BigDecimal,
    val goalInput: String,
    val selectedCategory: CategoryEnum? = null,
)

