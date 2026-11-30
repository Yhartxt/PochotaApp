package com.yharim.pochota.di

import com.yharim.pochota.features.auth.data.AuthRepositoryImpl
import com.yharim.pochota.features.auth.domain.AuthRepository
import com.yharim.pochota.features.enciclopedia.data.PlantaRepositoryImpl
import com.yharim.pochota.features.enciclopedia.domain.PlantaRepository
import com.yharim.pochota.features.favoritos.data.FavoritosRepositoryImpl
import com.yharim.pochota.features.favoritos.domain.FavoritosRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindPlantaRepository(
        impl: PlantaRepositoryImpl
    ): PlantaRepository

    @Binds
    @Singleton
    abstract fun bindFavoritosRepository(
        impl: FavoritosRepositoryImpl
    ): FavoritosRepository
}
