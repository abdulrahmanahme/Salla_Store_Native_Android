package com.example.salla.features.search.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.salla.data.model.Product
import com.example.salla.data.repository.FavoriteRepository
import com.example.salla.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {
    fun retry() {
        loadProducts()
    }
    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState = _uiState.asStateFlow()

    private var allProducts: List<Product> = emptyList()
    private var searchJob: Job? = null

    init {
        loadProducts()
        observeFavorites()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                allProducts = productRepository.getProducts()

                _uiState.update {
                    it.copy(
                        products = allProducts,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Could not load products"
                    )
                }
            }
        }
    }

    fun onQueryChange(query: String) {
        _uiState.update {
            it.copy(query = query)
        }

        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            delay(400)

            val filteredProducts = if (query.isBlank()) {
                allProducts
            } else {
                allProducts.filter { product ->
                    product.title.contains(query, ignoreCase = true) ||
                            product.category.contains(query, ignoreCase = true)
                }
            }

            _uiState.update {
                it.copy(products = filteredProducts)
            }
        }
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            favoriteRepository.favorites.collect { favorites ->
                _uiState.update {
                    it.copy(
                        favoriteIds = favorites.map { product ->
                            product.id
                        }.toSet()
                    )
                }
            }
        }
    }

    fun toggleFavorite(product: Product) {
        viewModelScope.launch {
            favoriteRepository.toggleFavorite(product)
        }
    }
}