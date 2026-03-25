package com.example.finmanager.data.datasources

import com.example.finmanager.data.local.entities.InvestmentLocalEntity
import kotlinx.coroutines.flow.Flow

interface LocalInvestmentDatasource {
    fun getAll(): Flow<List<InvestmentLocalEntity>>
    suspend fun insert(investment: InvestmentLocalEntity): Long
    suspend fun delete(investment: InvestmentLocalEntity)
}