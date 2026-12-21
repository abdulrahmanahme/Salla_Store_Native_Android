package com.example.salla.features.search.presentation
import com.example.salla.data.model.Product

data class SearchUiState(
    val query: String = "",
    val products: List<Product> = emptyList(),
    val favoriteIds: Set<Int> = emptySet(),
    val isLoading: Boolean = false,
    val error: String? = null
)