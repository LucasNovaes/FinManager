package com.example.finmanager.utils.ui

data class UiState<T>(
    val isLoading: Boolean = false,
    val items: List<T> = emptyList(),
    val error: String? = null
)