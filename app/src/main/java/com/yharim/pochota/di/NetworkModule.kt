package com.yharim.pochota.di

import dagger.Module
import dagger.hilt.InstallIn
 // Or SingletonComponent from dagger.hilt.components
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    // Provisión de Retrofit, OkHttpClient y APIs de los servicios
}
