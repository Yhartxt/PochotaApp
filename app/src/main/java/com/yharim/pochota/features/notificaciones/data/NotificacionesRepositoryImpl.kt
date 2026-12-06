package com.yharim.pochota.features.notificaciones.data

import com.google.firebase.messaging.FirebaseMessaging
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.network.map
import com.yharim.pochota.core.network.safeApiCall
import com.yharim.pochota.core.session.LimpiableAlCerrarSesion
import com.yharim.pochota.core.storage.TokenStore
import com.yharim.pochota.features.notificaciones.data.dto.RegistrarFcmTokenRequestDto
import com.yharim.pochota.features.notificaciones.data.mapper.toDomain
import com.yharim.pochota.features.notificaciones.domain.Notificacion
import com.yharim.pochota.features.notificaciones.domain.NotificacionesRepository
import javax.inject.Inject
import kotlin.coroutines.resume
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.suspendCancellableCoroutine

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

    override suspend fun registrarFcmToken(tokenFcm: String): ApiResult<Unit> {
        if (tokenFcm.isBlank()) return ApiResult.Error("Token FCM no válido.")
        val tokenSesion = tokenStore.token.first()
        if (tokenSesion.isNullOrBlank()) {
            return ApiResult.Error("Tu sesión no es válida. Vuelve a iniciar sesión.")
        }

        return safeApiCall {
            api.registrarFcmToken(RegistrarFcmTokenRequestDto(tokenFcm))
        }.map { }
    }

    override suspend fun registrarFcmTokenActual(): ApiResult<Unit> {
        val fcmToken = obtenerFcmTokenDeFirebase()
        if (fcmToken.isNullOrBlank()) {
            return ApiResult.Error("No se pudo obtener el token de notificaciones del dispositivo.")
        }
        return registrarFcmToken(fcmToken)
    }

    private suspend fun obtenerFcmTokenDeFirebase(): String? =
        suspendCancellableCoroutine { continuation ->
            FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    continuation.resume(task.result)
                } else {
                    continuation.resume(null)
                }
            }
        }

    override fun limpiarAlCerrarSesion() {
        cache.clear()
    }
}

