package com.example.finmanager.domain.usecases

import com.example.finmanager.data.repositories.InvestmentRepository
import com.example.finmanager.domain.entities.InvestmentEntity
import kotlinx.coroutines.flow.Flow

class GetInvestmentsUsecase(private val repository: InvestmentRepository) {
    fun execute(): Flow<List<InvestmentEntity>> {
        return repository.getInvestments()
    }
}