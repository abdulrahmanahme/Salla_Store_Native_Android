package com.example.salla.features.product_details.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.salla.data.repository.FavoriteRepository
import com.example.salla.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val productRepository: ProductRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {
    fun retry() {
        getProduct()
    }
    private val productId: Int =
        checkNotNull(savedStateHandle["productId"])

    private val _uiState =
        MutableStateFlow(ProductDetailsUiState())

    val uiState = _uiState.asStateFlow()

    init {
        getProduct()
        observeFavorite()
    }

    private fun getProduct() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val product =
                    productRepository.getProductById(productId)

                _uiState.update {
                    it.copy(
                        product = product,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Could not load product"
                    )
                }
            }
        }
    }

    private fun observeFavorite() {
        viewModelScope.launch {
            favoriteRepository.isFavorite(productId).collect { isFavorite ->
                _uiState.update {
                    it.copy(isFavorite = isFavorite)
                }
            }
        }
    }

    fun toggleFavorite() {
        val product = _uiState.value.product ?: return

        viewModelScope.launch {
            favoriteRepository.toggleFavorite(product)
        }
    }
}