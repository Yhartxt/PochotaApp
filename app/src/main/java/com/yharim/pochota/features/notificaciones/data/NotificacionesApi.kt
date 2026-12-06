package com.yharim.pochota.features.notificaciones.data

import com.yharim.pochota.core.network.ApiResponseDto
import com.yharim.pochota.features.notificaciones.data.dto.NotificacionDto
import com.yharim.pochota.features.notificaciones.data.dto.RegistrarFcmTokenRequestDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface NotificacionesApi {

    @GET("usuarios/{id}/notificaciones")
    suspend fun listar(@Path("id") usuarioId: Int): ApiResponseDto<List<NotificacionDto>>

    @POST("usuarios/token-fcm")
    suspend fun registrarFcmToken(
        @Body request: RegistrarFcmTokenRequestDto
    ): ApiResponseDto<Any?>
}
