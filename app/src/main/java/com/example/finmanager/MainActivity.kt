package com.example.finmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.finmanager.ui.screen.MainScreen
import com.example.finmanager.ui.theme.FinManagerTheme
import com.example.finmanager.viewmodel.HomeViewModel
import com.example.finmanager.viewmodel.HomeViewModelFactory

class MainActivity : ComponentActivity() {
    private val homeViewModel: HomeViewModel by viewModels {
        val app = application as FinManagerApplication
        HomeViewModelFactory(
            getInvestmentsUsecase = app.getInvestmentsUsecase,
            createInvestmentUsecase = app.createInvestmentUsecase,
            deleteInvestmentUsecase = app.deleteInvestmentUsecase,
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinManagerTheme {
                MainScreen(viewModel = homeViewModel)
            }
        }
    }
}