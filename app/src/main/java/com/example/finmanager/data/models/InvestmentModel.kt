package com.example.finmanager.data.models

import com.example.finmanager.domain.entities.InvestmentEntity
import com.example.finmanager.domain.enum.CategoryEnum
import java.math.BigDecimal

data class InvestmentModel(
    val id: Long,
    val institutionName: String,
    val amount: BigDecimal,
    val imageUrl: String,
    val category: CategoryEnum,
) {
    fun toEntity(): InvestmentEntity {
        return InvestmentEntity(
            id = id,
            institutionName = institutionName,
            amount = amount,
            imageUrl = imageUrl,
            category = category
        )
    }

    companion object {
        fun fromEntity(entity: InvestmentEntity): InvestmentModel {
            return InvestmentModel(
                id = entity.id,
                institutionName = entity.institutionName,
                amount = entity.amount,
                imageUrl = entity.imageUrl,
                category = entity.category
            )
        }
    }
}