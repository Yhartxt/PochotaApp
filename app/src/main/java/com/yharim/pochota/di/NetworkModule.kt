package com.yharim.pochota.di

import com.yharim.pochota.core.network.ApiConstants
import com.yharim.pochota.core.network.AuthInterceptor
import com.yharim.pochota.features.auth.data.AuthApi
import com.yharim.pochota.features.comunidad.data.ComunidadApi
import com.yharim.pochota.features.enciclopedia.data.PlantaApi
import com.yharim.pochota.features.favoritos.data.FavoritosApi
import com.yharim.pochota.features.notificaciones.data.NotificacionesApi
import com.yharim.pochota.features.perfil.data.PerfilApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(authInterceptor: AuthInterceptor): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
            redactHeader("Authorization")
        }
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(logging)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi =
        retrofit.create(AuthApi::class.java)

    @Provides
    @Singleton
    fun providePlantaApi(retrofit: Retrofit): PlantaApi =
        retrofit.create(PlantaApi::class.java)

    @Provides
    @Singleton
    fun provideFavoritosApi(retrofit: Retrofit): FavoritosApi =
        retrofit.create(FavoritosApi::class.java)

    @Provides
    @Singleton
    fun provideComunidadApi(retrofit: Retrofit): ComunidadApi =
        retrofit.create(ComunidadApi::class.java)

    @Provides
    @Singleton
    fun providePerfilApi(retrofit: Retrofit): PerfilApi =
        retrofit.create(PerfilApi::class.java)

    @Provides
    @Singleton
    fun provideNotificacionesApi(retrofit: Retrofit): NotificacionesApi =
        retrofit.create(NotificacionesApi::class.java)
}
