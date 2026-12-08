package com.yharim.pochota.features.auth.data

import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.network.safeApiCall
import com.yharim.pochota.core.storage.TokenStore
import com.yharim.pochota.features.auth.data.dto.LoginRequestDto
import com.yharim.pochota.features.auth.data.dto.RegistroRequestDto
import com.yharim.pochota.features.auth.data.mapper.toDomain
import com.yharim.pochota.features.auth.domain.AuthRepository
import com.yharim.pochota.features.auth.domain.Usuario
import com.yharim.pochota.features.notificaciones.domain.NotificacionesRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi,
    private val tokenStore: TokenStore,
    private val notificacionesRepository: NotificacionesRepository
) : AuthRepository {

    override suspend fun iniciarSesion(
        correo: String,
        contrasena: String
    ): ApiResult<Usuario> {
        val resultado = safeApiCall { api.login(LoginRequestDto(correo, contrasena)) }

        return when (resultado) {
            is ApiResult.Success -> {
                val datos = resultado.data.data
                val token = datos?.token
                val usuarioId = datos?.usuarioId
                when {
                    datos == null || token.isNullOrBlank() ->
                        ApiResult.Error("Respuesta inválida del servidor.")
                    usuarioId == null ->
                        ApiResult.Error("Esta cuenta no tiene perfil de la app móvil.")
                    else -> {
                        tokenStore.guardarSesion(token, usuarioId)
                        tokenStore.guardarCredenciales(correo, contrasena)
                        notificacionesRepository.registrarFcmTokenActual()
                        ApiResult.Success(datos.toDomain(usuarioId))
                    }
                }
            }
            is ApiResult.Error -> resultado
            is ApiResult.Loading -> ApiResult.Loading
        }
    }

    override suspend fun registrar(
        nombre: String,
        nombreUsuario: String,
        correo: String,
        contrasena: String
    ): ApiResult<Usuario> {
        val resultado = safeApiCall {
            api.registrar(RegistroRequestDto(nombre = nombre, correo = correo, contrasena = contrasena, nombreUsuario = nombreUsuario))
        }

        return when (resultado) {
            is ApiResult.Success -> {
                // Una vez registrado con éxito, iniciamos sesión automáticamente para obtener y guardar el token
                iniciarSesion(correo, contrasena)
            }
            is ApiResult.Error -> resultado
            is ApiResult.Loading -> ApiResult.Loading
        }
    }
}
