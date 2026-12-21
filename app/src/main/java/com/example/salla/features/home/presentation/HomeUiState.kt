package com.example.salla.features.home.presentation

import com.example.salla.data.model.Product

data class HomeUiState(
    val products: List<Product> = emptyList(),
    val favoriteIds: Set<Int> = emptySet(),
    val isLoading: Boolean = false,
    val error: String? = null
)
