package com.example.salla.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.salla.data.model.Product

@Entity(tableName = "favorites")
data class FavoriteEntity(

    @PrimaryKey
    val id: Int,

    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: Double,
    val ratingCount: Int
)

fun Product.toFavoriteEntity(): FavoriteEntity {
    return FavoriteEntity(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image,
        rating = rating,
        ratingCount = ratingCount
    )
}

fun FavoriteEntity.toProduct(): Product {
    return Product(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image,
        rating = rating,
        ratingCount = ratingCount
    )
}