package com.example.finmanager.data.repositories

import com.example.finmanager.data.datasources.LocalInvestmentDatasource
import com.example.finmanager.data.mappers.toDomain
import com.example.finmanager.data.mappers.toLocal
import com.example.finmanager.domain.entities.InvestmentEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class InvestmentRepository(private val localInvestmentDatasource: LocalInvestmentDatasource) {
    fun getInvestments(): Flow<List<InvestmentEntity>> {
        return localInvestmentDatasource.getAll().map { localList ->
            localList.map { localEntity ->
                localEntity.toDomain()
            }
        }
    }

    suspend fun insertInvestment(investment: InvestmentEntity): Long {
        return localInvestmentDatasource.insert(investment.toLocal())
    }

    suspend fun deleteInvestment(investment: InvestmentEntity) {
        localInvestmentDatasource.delete(investment.toLocal())
    }
}