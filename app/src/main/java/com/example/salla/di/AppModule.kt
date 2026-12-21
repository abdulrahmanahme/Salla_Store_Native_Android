package com.example.salla.di

import android.content.Context
import androidx.room.Room
import com.example.salla.core.database.SallaDatabase
import com.example.salla.core.network.RetrofitClient
import com.example.salla.data.local.FavoriteDao
import com.example.salla.data.remote.ProductApi
import com.example.salla.data.repository.FavoriteRepository
import com.example.salla.data.repository.ProductRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideProductApi(): ProductApi {
        return RetrofitClient.retrofit.create(ProductApi::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): SallaDatabase {
        return Room.databaseBuilder(
            context,
            SallaDatabase::class.java,
            "salla_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideFavoriteDao(
        database: SallaDatabase
    ): FavoriteDao {
        return database.favoriteDao()
    }

    @Provides
    @Singleton
    fun provideProductRepository(
        api: ProductApi
    ): ProductRepository {
        return ProductRepository(api)
    }

    @Provides
    @Singleton
    fun provideFavoriteRepository(
        dao: FavoriteDao
    ): FavoriteRepository {
        return FavoriteRepository(dao)
    }
}
