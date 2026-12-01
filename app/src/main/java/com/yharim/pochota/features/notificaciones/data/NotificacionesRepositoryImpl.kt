package com.yharim.pochota.features.notificaciones.data

import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.network.map
import com.yharim.pochota.core.network.safeApiCall
import com.yharim.pochota.core.session.LimpiableAlCerrarSesion
import com.yharim.pochota.core.storage.TokenStore
import com.yharim.pochota.features.notificaciones.data.mapper.toDomain
import com.yharim.pochota.features.notificaciones.domain.Notificacion
import com.yharim.pochota.features.notificaciones.domain.NotificacionesRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.first

class NotificacionesRepositoryImpl @Inject constructor(
    private val api: NotificacionesApi,
    private val tokenStore: TokenStore
) : NotificacionesRepository, LimpiableAlCerrarSesion {

    private val cache = mutableListOf<Notificacion>()

    override suspend fun listar(): ApiResult<List<Notificacion>> {
        val usuarioId = tokenStore.usuarioId.first()
            ?: return ApiResult.Error("Tu sesión no es válida. Vuelve a iniciar sesión.")

        return safeApiCall { api.listar(usuarioId) }.map { respuesta ->
            val lista = respuesta.data.orEmpty().mapNotNull { it.toDomain() }
            cache.clear()
            cache.addAll(lista)
            lista
        }
    }

    override fun limpiarAlCerrarSesion() {
        cache.clear()
    }
}

