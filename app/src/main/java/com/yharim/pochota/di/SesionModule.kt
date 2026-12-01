package com.yharim.pochota.di

import com.yharim.pochota.core.session.LimpiableAlCerrarSesion
import com.yharim.pochota.features.comunidad.data.ComunidadRepositoryImpl
import com.yharim.pochota.features.favoritos.data.FavoritosRepositoryImpl
import com.yharim.pochota.features.notificaciones.data.NotificacionesRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet

@Module
@InstallIn(SingletonComponent::class)
abstract class SesionModule {

    @Binds
    @IntoSet
    abstract fun bindFavoritosLimpiable(impl: FavoritosRepositoryImpl): LimpiableAlCerrarSesion

    @Binds
    @IntoSet
    abstract fun bindComunidadLimpiable(impl: ComunidadRepositoryImpl): LimpiableAlCerrarSesion

    @Binds
    @IntoSet
    abstract fun bindNotificacionesLimpiable(impl: NotificacionesRepositoryImpl): LimpiableAlCerrarSesion
}
