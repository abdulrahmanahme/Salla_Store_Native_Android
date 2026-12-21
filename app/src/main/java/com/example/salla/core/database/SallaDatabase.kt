package com.example.salla.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.salla.data.local.FavoriteDao
import com.example.salla.data.local.FavoriteEntity

@Database(
    entities = [FavoriteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SallaDatabase : RoomDatabase() {

    abstract fun favoriteDao(): FavoriteDao
}