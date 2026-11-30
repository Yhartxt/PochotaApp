package com.yharim.pochota.features.favoritos.data

import com.yharim.pochota.core.network.ApiResponseDto
import com.yharim.pochota.features.favoritos.data.dto.FavoritoDataDto
import com.yharim.pochota.features.favoritos.data.dto.FavoritoDto
import com.yharim.pochota.features.favoritos.data.dto.FavoritoRequestDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface FavoritosApi {

    @GET("usuarios/{id}/favoritos")
    suspend fun listar(@Path("id") usuarioId: Int): ApiResponseDto<List<FavoritoDto>>

    @POST("favoritos")
    suspend fun agregar(@Body request: FavoritoRequestDto): ApiResponseDto<FavoritoDataDto>

    @DELETE("favoritos/{planta_id}")
    suspend fun quitar(@Path("planta_id") plantaId: Int): ApiResponseDto<FavoritoDataDto>
}
