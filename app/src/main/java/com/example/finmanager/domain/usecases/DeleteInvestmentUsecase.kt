package com.example.finmanager.domain.usecases

import com.example.finmanager.data.repositories.InvestmentRepository
import com.example.finmanager.domain.entities.InvestmentEntity

class DeleteInvestmentUsecase(private val repository: InvestmentRepository) {
    suspend fun execute(investment: InvestmentEntity) {
        return repository.deleteInvestment(investment)
    }
}