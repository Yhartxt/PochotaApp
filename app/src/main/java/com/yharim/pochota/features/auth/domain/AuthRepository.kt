package com.yharim.pochota.features.auth.domain

import com.yharim.pochota.core.network.ApiResult

interface AuthRepository {
    suspend fun iniciarSesion(correo: String, contrasena: String): ApiResult<Usuario>
}
