package com.example.salla.data.repository

import com.example.salla.data.model.Product
import com.example.salla.data.model.toProduct
import com.example.salla.data.remote.ProductApi

class ProductRepository(
    private val api: ProductApi
) {

    suspend fun getProducts(): List<Product> {
        return api.getProducts().map { it.toProduct() }
    }

    suspend fun getProductById(id: Int): Product {
        return api.getProductById(id).toProduct()
    }

    suspend fun getCategories(): List<String> {
        return api.getCategories()
    }

    suspend fun getProductsByCategory(category: String): List<Product> {
        return api.getProductsByCategory(category).map { it.toProduct() }
    }

    suspend fun searchProducts(query: String): List<Product> {
        return api.getProducts().map { it.toProduct() }
            .filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.category.contains(query, ignoreCase = true)
            }
    }
}
