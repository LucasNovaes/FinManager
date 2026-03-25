package com.example.finmanager.data.mappers

import com.example.finmanager.data.local.entities.InvestmentLocalEntity
import com.example.finmanager.domain.entities.InvestmentEntity
import com.example.finmanager.domain.enum.CategoryEnum
import java.math.BigDecimal

fun InvestmentLocalEntity.toDomain(): InvestmentEntity {
    return InvestmentEntity(
        id = id,
        institutionName = institutionName.orEmpty(),
        amount = BigDecimal.valueOf(amount ?: 0L, 2),
        imageUrl = imageUrl.orEmpty(),
        category = category
            ?.let { CategoryEnum.valueOf(it) }
            ?: CategoryEnum.OTHER
    )
}

fun InvestmentEntity.toLocal(): InvestmentLocalEntity {
    return InvestmentLocalEntity(
        id = id,
        institutionName = institutionName,
        amount = amount.movePointRight(2).longValueExact(),
        imageUrl = imageUrl,
        category = category.name
    )
}
