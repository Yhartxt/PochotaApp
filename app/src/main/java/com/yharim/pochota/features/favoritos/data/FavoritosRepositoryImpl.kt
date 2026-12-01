package com.yharim.pochota.features.favoritos.data

import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.network.safeApiCall
import com.yharim.pochota.core.session.LimpiableAlCerrarSesion
import com.yharim.pochota.core.storage.TokenStore
import com.yharim.pochota.features.favoritos.data.dto.FavoritoRequestDto
import com.yharim.pochota.features.favoritos.data.mapper.toDomain
import com.yharim.pochota.features.favoritos.domain.FavoritosRepository
import com.yharim.pochota.features.favoritos.domain.PlantaFavorita
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@Singleton
class FavoritosRepositoryImpl @Inject constructor(
    private val api: FavoritosApi,
    private val tokenStore: TokenStore
) : FavoritosRepository, LimpiableAlCerrarSesion {

    override fun limpiarAlCerrarSesion() = limpiar()

    private val _favoritos = MutableStateFlow<List<PlantaFavorita>>(emptyList())
    override val favoritos: StateFlow<List<PlantaFavorita>> = _favoritos.asStateFlow()

    private val mutex = Mutex()
    private var cargado = false

    override suspend fun cargarSiHaceFalta(): ApiResult<Unit> = mutex.withLock {
        if (cargado) ApiResult.Success(Unit) else descargar()
    }

    override suspend fun cargar(): ApiResult<Unit> = mutex.withLock { descargar() }

    private suspend fun descargar(): ApiResult<Unit> {
        val usuarioId = tokenStore.usuarioId.first()
            ?: return ApiResult.Error("Tu sesión no es válida. Vuelve a iniciar sesión.")

        return when (val resultado = safeApiCall { api.listar(usuarioId) }) {
            is ApiResult.Success -> {
                _favoritos.value = resultado.data.data.orEmpty().mapNotNull { it.toDomain() }
                cargado = true
                ApiResult.Success(Unit)
            }
            is ApiResult.Error -> resultado
            is ApiResult.Loading -> ApiResult.Loading
        }
    }

    override suspend fun agregar(planta: PlantaFavorita): ApiResult<Unit> {
        val resultado = safeApiCall { api.agregar(FavoritoRequestDto(planta.id)) }
        return when {
            resultado is ApiResult.Success -> {
                registrarAlta(planta)
                ApiResult.Success(Unit)
            }
            // 409 = "ya estaba en favoritos": el estado final es el que se quería.
            resultado is ApiResult.Error && resultado.code == 409 -> {
                registrarAlta(planta)
                ApiResult.Success(Unit)
            }
            resultado is ApiResult.Error -> resultado
            else -> ApiResult.Error("Error inesperado.")
        }
    }

    override suspend fun quitar(plantaId: Int): ApiResult<Unit> {
        val resultado = safeApiCall { api.quitar(plantaId) }
        return when {
            resultado is ApiResult.Success -> {
                registrarBaja(plantaId)
                ApiResult.Success(Unit)
            }
            // 404 = "ya no estaba en favoritos": tampoco es un error para el usuario.
            resultado is ApiResult.Error && resultado.code == 404 -> {
                registrarBaja(plantaId)
                ApiResult.Success(Unit)
            }
            resultado is ApiResult.Error -> resultado
            else -> ApiResult.Error("Error inesperado.")
        }
    }

    override fun limpiar() {
        _favoritos.value = emptyList()
        cargado = false
    }

    private fun registrarAlta(planta: PlantaFavorita) {
        _favoritos.update { actual ->
            if (actual.any { it.id == planta.id }) actual else actual + planta
        }
    }

    private fun registrarBaja(plantaId: Int) {
        _favoritos.update { actual -> actual.filterNot { it.id == plantaId } }
    }
}
