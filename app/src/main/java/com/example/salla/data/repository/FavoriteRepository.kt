package com.example.salla.data.repository
import com.example.salla.data.local.FavoriteDao
import com.example.salla.data.local.toFavoriteEntity
import com.example.salla.data.local.toProduct
import com.example.salla.data.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoriteRepository(
    private val dao: FavoriteDao
) {

    val favorites: Flow<List<Product>> =
        dao.getAllFavorites().map { entities ->
            entities.map { it.toProduct() }
        }

    fun isFavorite(id: Int): Flow<Boolean> {
        return dao.isFavorite(id)
    }

    suspend fun toggleFavorite(product: Product) {

        val isFavorite = dao.isFavoriteOnce(product.id)

        if (isFavorite) {
            dao.removeFavorite(product.id)
        } else {
            dao.addFavorite(product.toFavoriteEntity())
        }
    }

    suspend fun removeFavorite(id: Int) {
        dao.removeFavorite(id)
    }
}
