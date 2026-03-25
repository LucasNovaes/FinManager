package com.example.finmanager.domain

import com.example.finmanager.data.repositories.InvestmentRepository
import kotlinx.coroutines.flow.Flow

class GetInvestmentsUsecase(private val repository: InvestmentRepository) {
    fun execute(): Flow<List<InvestmentEntity>> {
        return repository.getInvestments()
    }
}