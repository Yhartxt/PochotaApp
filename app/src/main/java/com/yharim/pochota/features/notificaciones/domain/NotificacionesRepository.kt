package com.yharim.pochota.features.notificaciones.domain

import com.yharim.pochota.core.network.ApiResult

interface NotificacionesRepository {
    suspend fun listar(): ApiResult<List<Notificacion>>
}
