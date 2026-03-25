package com.example.finmanager.ui.screen

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.finmanager.domain.CategoryEnum
import com.example.finmanager.ui.components.AppCard
import com.example.finmanager.ui.components.GoalCategoryRing
import com.example.finmanager.utils.format.MoneyFormat
import com.example.finmanager.viewmodel.HomeViewModel

@Composable
fun MainScreen(viewModel: HomeViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()
    var newItemTitle by rememberSaveable { mutableStateOf("") }
    var newItemAmount by rememberSaveable { mutableStateOf("") }
    var newItemCategory by rememberSaveable { mutableStateOf(CategoryEnum.CDI) }
    var formError by rememberSaveable { mutableStateOf<String?>(null) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        when {
            state.isLoading -> {
                CircularProgressIndicator()
            }

            state.error != null -> {
                Text("Error ${state.error}")
            }

            else -> {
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

                    AppCard(
                        title = "Adicionar novo item",
                        subtitle = "Inclua um investimento manualmente",
                    ) {
                        OutlinedTextField(
                            value = newItemTitle,
                            onValueChange = { newItemTitle = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Instituição") },
                            singleLine = true,
                        )

                        OutlinedTextField(
                            value = newItemAmount,
                            onValueChange = { newItemAmount = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Valor") },
                            singleLine = true,
                        )

                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            CategoryEnum.values().forEach { category ->
                                AssistChip(
                                    onClick = { newItemCategory = category },
                                    label = { Text(category.name) },
                                    leadingIcon = if (newItemCategory == category) {
                                        {
                                            Icon(
                                                Icons.Filled.Check,
                                                contentDescription = ""
                                            )
                                        }
                                    } else {
                                        null
                                    },
                                )
                            }
                        }

                        Button(
                            onClick = {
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
                                    formError =
                                        "Preencha instituição e valor válido maior que zero."
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text("Adicionar item")
                        }

                        formError?.let {
                            Text(
                                text = it,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                            )
                        }
                    }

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

                    listedItems.forEach { item ->
                        AppCard(
                            title = item.institutionName,
                            subtitle = item.category.name,
                            value = MoneyFormat.formatAsCurrency(item.amount)
                        )
                    }
                }
            }
        }
    }
}