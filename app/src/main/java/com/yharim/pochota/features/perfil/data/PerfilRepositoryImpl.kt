package com.yharim.pochota.features.perfil.data

import com.yharim.pochota.core.network.ApiResponseDto
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.network.safeApiCall
import com.yharim.pochota.core.storage.TokenStore
import com.yharim.pochota.features.perfil.data.dto.PerfilDto
import com.yharim.pochota.features.perfil.data.dto.PerfilPatchRequestDto
import com.yharim.pochota.features.perfil.data.mapper.toDomain
import com.yharim.pochota.features.perfil.domain.Perfil
import com.yharim.pochota.features.perfil.domain.PerfilRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.first

class PerfilRepositoryImpl @Inject constructor(
    private val api: PerfilApi,
    private val tokenStore: TokenStore
) : PerfilRepository {

    override suspend fun obtenerPerfilPropio(): ApiResult<Perfil> {
        val usuarioId = tokenStore.usuarioId.first() ?: return sesionInvalida()
        return safeApiCall { api.obtener(usuarioId) }.aPerfil()
    }

    override suspend fun actualizarBiografia(biografia: String): ApiResult<Perfil> {
        val usuarioId = tokenStore.usuarioId.first() ?: return sesionInvalida()
        return safeApiCall { api.actualizar(usuarioId, PerfilPatchRequestDto(biografia)) }.aPerfil()
    }

    private fun ApiResult<ApiResponseDto<PerfilDto>>.aPerfil(): ApiResult<Perfil> =
        when (this) {
            is ApiResult.Success ->
                data.data?.toDomain()?.let { ApiResult.Success(it) }
                    ?: ApiResult.Error("Respuesta inválida del servidor.")
            is ApiResult.Error -> this
            is ApiResult.Loading -> ApiResult.Loading
        }

    private fun sesionInvalida() =
        ApiResult.Error("Tu sesión no es válida. Vuelve a iniciar sesión.")
}
