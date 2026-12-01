package com.yharim.pochota.features.perfil.data

import com.yharim.pochota.core.network.ApiResponseDto
import com.yharim.pochota.features.perfil.data.dto.PerfilDto
import com.yharim.pochota.features.perfil.data.dto.PerfilPatchRequestDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path

interface PerfilApi {

    @GET("usuarios/{id}")
    suspend fun obtener(@Path("id") usuarioId: Int): ApiResponseDto<PerfilDto>

    @PATCH("usuarios/{id}")
    suspend fun actualizar(
        @Path("id") usuarioId: Int,
        @Body request: PerfilPatchRequestDto
    ): ApiResponseDto<PerfilDto>
}
