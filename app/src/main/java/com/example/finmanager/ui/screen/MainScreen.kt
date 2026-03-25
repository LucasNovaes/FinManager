package com.example.finmanager.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.finmanager.domain.entities.InvestmentEntity
import com.example.finmanager.domain.enum.CategoryEnum
import com.example.finmanager.ui.components.alerts.AppAlert
import com.example.finmanager.ui.components.cards.AddInvestmentCard
import com.example.finmanager.ui.components.cards.AppCard
import com.example.finmanager.ui.components.ring.GoalCategoryRing
import com.example.finmanager.utils.format.MoneyFormat
import com.example.finmanager.viewmodel.HomeViewModel

@Composable
fun MainScreen(viewModel: HomeViewModel) {
    val state by viewModel.uiState.collectAsState()
    var isAddInvestmentExpanded by rememberSaveable { mutableStateOf(false) }
    var newItemTitle by rememberSaveable { mutableStateOf("") }
    var newItemAmount by rememberSaveable { mutableStateOf("") }
    var newItemCategory by rememberSaveable { mutableStateOf(CategoryEnum.CDI) }
    var formError by rememberSaveable { mutableStateOf<String?>(null) }
    var itemToDelete by remember { mutableStateOf<InvestmentEntity?>(null) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {


            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AppCard(
                    title = "Meta de investimentos",
                    subtitle = "Ajuste por campo ou slider",
                ) {
                    OutlinedTextField(
                        value = state.goalInput,
                        onValueChange = viewModel::updateGoalInput,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Meta") },
                        singleLine = true,
                    )

                    Slider(
                        value = state.goalAmount.toFloat().coerceIn(1000f, 100000f),
                        onValueChange = viewModel::updateGoalFromSlider,
                        valueRange = 1000f..100000f,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Text(
                        text = "Meta atual: ${MoneyFormat.formatAsCurrency(state.goalAmount)}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }

                GoalCategoryRing(
                    items = state.items,
                    goalAmount = state.goalAmount,
                    selectedCategory = state.selectedCategory,
                    onCategoryClick = viewModel::toggleCategoryFilter,
                    modifier = Modifier.fillMaxWidth(),
                )

                val listedItems = if (state.selectedCategory == null) {
                    state.items
                } else {
                    state.items.filter { it.category == state.selectedCategory }
                }

                if (state.selectedCategory != null) {
                    Text(
                        text = "Lista filtrada por: ${state.selectedCategory!!.name}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }

                AddInvestmentCard(
                    isExpanded = isAddInvestmentExpanded,
                    title = newItemTitle,
                    amount = newItemAmount,
                    selectedCategory = newItemCategory,
                    formError = formError,
                    onToggleExpand = {
                        isAddInvestmentExpanded = !isAddInvestmentExpanded
                    },
                    onTitleChange = { newItemTitle = it },
                    onAmountChange = { newItemAmount = it },
                    onCategoryChange = { newItemCategory = it },
                    onAddClick = {
                        val added = viewModel.addInvestment(
                            title = newItemTitle,
                            amountInput = newItemAmount,
                            category = newItemCategory,
                        )

                        if (added) {
                            newItemTitle = ""
                            newItemAmount = ""
                            formError = null
                        } else {
                            formError = "Preencha instituição e valor válido maior que zero."
                        }
                    },
                )

                listedItems.forEach { item ->
                    AppCard(
                        title = item.institutionName,
                        subtitle = item.category.name,
                        value = MoneyFormat.formatAsCurrency(item.amount),
                        onClickIcon = {
                            itemToDelete = item
                        },
                    )
                }
            }

            itemToDelete?.let { item ->
                AppAlert(
                    title = "Confirmar exclusão",
                    message = "Deseja excluir '${item.institutionName} - ${item.category.name}'?",
                    onConfirm = {
                        viewModel.deleteInvestment(item)
                        itemToDelete = null
                    },
                    onDismiss = { itemToDelete = null },
                    confirmButtonText = "Excluir",
                    dismissButtonText = "Cancelar"
                )
            }

            if (state.isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background.copy(alpha = 0.6f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.error?.let {
                AppAlert(
                    title = "Erro",
                    message = it,
                    onDismiss = { viewModel.clearError() },
                    onConfirm = { viewModel.clearError() },
                    confirmButtonText = "OK",
                    dismissButtonText = ""
                )
            }

        }
    }
}