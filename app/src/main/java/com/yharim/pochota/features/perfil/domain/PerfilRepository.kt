package com.yharim.pochota.features.perfil.domain

import com.yharim.pochota.core.network.ApiResult

interface PerfilRepository {
    /** Siempre el perfil de la sesión: el ID sale del token guardado, nunca de la navegación. */
    suspend fun obtenerPerfilPropio(): ApiResult<Perfil>

    /** Envía únicamente { biografia }. */
    suspend fun actualizarBiografia(biografia: String): ApiResult<Perfil>
}
