package com.yharim.pochota.features.enciclopedia.data

import com.yharim.pochota.core.network.ApiResponseDto
import com.yharim.pochota.features.enciclopedia.data.dto.CategoriaDto
import com.yharim.pochota.features.enciclopedia.data.dto.PlantaDetalleDto
import com.yharim.pochota.features.enciclopedia.data.dto.PlantasResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PlantaApi {

    @GET("plantas")
    suspend fun listarPlantas(
        @Query("buscar") buscar: String?,
        @Query("categoria") categoria: Int?,
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): PlantasResponseDto

    @GET("plantas/{id}")
    suspend fun obtenerPlanta(@Path("id") id: Int): ApiResponseDto<PlantaDetalleDto>

    @GET("categorias")
    suspend fun obtenerCategorias(): ApiResponseDto<List<CategoriaDto>>
}
