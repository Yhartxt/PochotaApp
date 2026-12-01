package com.yharim.pochota.di

import com.yharim.pochota.features.auth.data.AuthRepositoryImpl
import com.yharim.pochota.features.auth.domain.AuthRepository
import com.yharim.pochota.features.comunidad.data.ComunidadRepositoryImpl
import com.yharim.pochota.features.comunidad.domain.ComunidadRepository
import com.yharim.pochota.features.enciclopedia.data.PlantaRepositoryImpl
import com.yharim.pochota.features.enciclopedia.domain.PlantaRepository
import com.yharim.pochota.features.favoritos.data.FavoritosRepositoryImpl
import com.yharim.pochota.features.favoritos.domain.FavoritosRepository
import com.yharim.pochota.features.notificaciones.data.NotificacionesRepositoryImpl
import com.yharim.pochota.features.notificaciones.domain.NotificacionesRepository
import com.yharim.pochota.features.perfil.data.PerfilRepositoryImpl
import com.yharim.pochota.features.perfil.domain.PerfilRepository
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

    @Binds
    @Singleton
    abstract fun bindComunidadRepository(
        impl: ComunidadRepositoryImpl
    ): ComunidadRepository

    @Binds
    @Singleton
    abstract fun bindPerfilesRepository(
        impl: PerfilRepositoryImpl
    ): PerfilRepository

    @Binds
    @Singleton
    abstract fun bindNotificacionesRepository(
        impl: NotificacionesRepositoryImpl
    ): NotificacionesRepository
}
