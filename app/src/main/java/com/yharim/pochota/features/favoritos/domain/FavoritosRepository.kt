package com.yharim.pochota.features.favoritos.domain

import com.yharim.pochota.core.network.ApiResult
import kotlinx.coroutines.flow.StateFlow

data class PlantaFavorita(
    val id: Int,
    val nombreComun: String,
    val nombreCientifico: String,
    val imagen: String?
)

interface FavoritosRepository {
    /** Fuente compartida: todas las pantallas observan esta misma lista. */
    val favoritos: StateFlow<List<PlantaFavorita>>

    /** Descarga la lista solo la primera vez. */
    suspend fun cargarSiHaceFalta(): ApiResult<Unit>

    /** Fuerza la descarga (para "Reintentar"). */
    suspend fun cargar(): ApiResult<Unit>

    suspend fun agregar(planta: PlantaFavorita): ApiResult<Unit>

    suspend fun quitar(plantaId: Int): ApiResult<Unit>

    /** Vacía la lista, para cuando se cierre la sesión. */
    fun limpiar()
}
