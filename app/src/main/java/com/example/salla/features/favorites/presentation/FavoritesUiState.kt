package com.example.salla.features.favorites.presentation

import com.example.salla.data.model.Product

data class FavoritesUiState(
    val products: List<Product> = emptyList()
)