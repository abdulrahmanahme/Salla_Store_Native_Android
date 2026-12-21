package com.example.salla.features.product_details.presentation
import com.example.salla.data.model.Product

data class ProductDetailsUiState(
    val product: Product? = null,
    val isFavorite: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)