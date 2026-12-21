package com.example.salla.features.search.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.salla.core.ui.components.ErrorView
import com.example.salla.core.ui.components.LoadingView
import com.example.salla.core.ui.components.ProductCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onBackClick: () -> Unit,
    onProductClick: (Int) -> Unit,
    viewModel: SearchViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Search Products") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp)
        ) {
            OutlinedTextField(
                value = state.query,
                onValueChange = viewModel::onQueryChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Search products...")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            when {
                state.isLoading -> LoadingView()

                state.error != null && state.products.isEmpty() -> {
                    ErrorView(
                        message = state.error!!,
                        onRetry = viewModel::retry
                    )
                }

                state.products.isEmpty() -> {
                    Text("No products found")
                }

                else -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = state.products,
                            key = { it.id }
                        ) { product ->

                            ProductCard(
                                product = product,
                                isFavorite = product.id in state.favoriteIds,
                                onFavoriteClick = {
                                    viewModel.toggleFavorite(product)
                                },
                                onProductClick = {
                                    onProductClick(product.id)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}