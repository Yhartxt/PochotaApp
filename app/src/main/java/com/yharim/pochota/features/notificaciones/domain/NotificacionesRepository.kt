package com.yharim.pochota.features.notificaciones.domain

import com.yharim.pochota.core.network.ApiResult

interface NotificacionesRepository {
    suspend fun listar(): ApiResult<List<Notificacion>>
    suspend fun registrarFcmToken(tokenFcm: String): ApiResult<Unit>
    suspend fun registrarFcmTokenActual(): ApiResult<Unit>
}
