package com.example.finmanager

import android.app.Application
import androidx.room.Room
import com.example.finmanager.data.datasources.LocalInvestmentDatasourceImpl
import com.example.finmanager.data.local.database.FinManagerDatabase
import com.example.finmanager.data.repositories.InvestmentRepository
import com.example.finmanager.domain.usecases.CreateInvestmentUsecase
import com.example.finmanager.domain.usecases.DeleteInvestmentUsecase
import com.example.finmanager.domain.usecases.GetInvestmentsUsecase

class FinManagerApplication : Application() {
    val database: FinManagerDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            FinManagerDatabase::class.java,
            DATABASE_NAME,
        ).build()
    }

    val investmentRepository: InvestmentRepository by lazy {
        val localDatasource = LocalInvestmentDatasourceImpl(database.investmentDao())
        InvestmentRepository(localDatasource)
    }

    val getInvestmentsUsecase: GetInvestmentsUsecase by lazy {
        GetInvestmentsUsecase(investmentRepository)
    }
    val createInvestmentUsecase: CreateInvestmentUsecase by lazy {
        CreateInvestmentUsecase(investmentRepository)
    }
    val deleteInvestmentUsecase: DeleteInvestmentUsecase by lazy {
        DeleteInvestmentUsecase(investmentRepository)
    }

    companion object {
        private const val DATABASE_NAME = "finmanager.db"
    }
}

