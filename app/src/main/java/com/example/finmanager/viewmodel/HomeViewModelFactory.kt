package com.example.finmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.finmanager.domain.usecases.CreateInvestmentUsecase
import com.example.finmanager.domain.usecases.DeleteInvestmentUsecase
import com.example.finmanager.domain.usecases.GetInvestmentsUsecase

class HomeViewModelFactory(
    private val getInvestmentsUsecase: GetInvestmentsUsecase,
    private val createInvestmentUsecase: CreateInvestmentUsecase,
    private val deleteInvestmentUsecase: DeleteInvestmentUsecase,
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(
                getInvestmentsUsecase = getInvestmentsUsecase,
                createInvestmentUsecase = createInvestmentUsecase,
                deleteInvestmentUsecase = deleteInvestmentUsecase,
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}

