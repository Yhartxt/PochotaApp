package com.yharim.pochota.features.enciclopedia.domain

import com.yharim.pochota.core.network.ApiResult

interface PlantaRepository {
    suspend fun listarPlantas(
        buscar: String?,
        categoriaId: Int?,
        pagina: Int,
        limite: Int
    ): ApiResult<PaginaPlantas>

    suspend fun obtenerPlanta(id: Int): ApiResult<PlantaDetalle>

    suspend fun obtenerCategorias(): ApiResult<List<Categoria>>
}
