package com.yharim.pochota.features.comunidad.data

import com.yharim.pochota.core.network.ApiResponseDto
import com.yharim.pochota.features.comunidad.data.dto.ComentarioDto
import com.yharim.pochota.features.comunidad.data.dto.ComentarioRequestDto
import com.yharim.pochota.features.comunidad.data.dto.IdDto
import com.yharim.pochota.features.comunidad.data.dto.PublicacionRequestDto
import com.yharim.pochota.features.comunidad.data.dto.PublicacionesResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ComunidadApi {

    @GET("publicaciones")
    suspend fun listar(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): PublicacionesResponseDto

    @POST("publicaciones")
    suspend fun crear(@Body request: PublicacionRequestDto): ApiResponseDto<IdDto>

    @GET("publicaciones/{id}/comentarios")
    suspend fun comentarios(@Path("id") publicacionId: Int): ApiResponseDto<List<ComentarioDto>>

    @POST("publicaciones/{id}/comentarios")
    suspend fun comentar(
        @Path("id") publicacionId: Int,
        @Body request: ComentarioRequestDto
    ): ApiResponseDto<IdDto>
}
