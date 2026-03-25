package com.example.finmanager.data.datasources

import com.example.finmanager.data.local.dao.InvestmentDao
import com.example.finmanager.data.local.entities.InvestmentLocalEntity
import kotlinx.coroutines.flow.Flow

class LocalInvestmentDatasourceImpl(
    private val dao: InvestmentDao
) : LocalInvestmentDatasource {

    override fun getAll(): Flow<List<InvestmentLocalEntity>> {
        return dao.getAll()
    }

    override suspend fun insert(investment: InvestmentLocalEntity): Long {
        return dao.insert(investment)
    }

    override suspend fun delete(investment: InvestmentLocalEntity) {
        dao.delete(investment)
    }
}