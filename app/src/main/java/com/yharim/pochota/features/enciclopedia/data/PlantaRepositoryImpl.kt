package com.yharim.pochota.features.enciclopedia.data

import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.network.map
import com.yharim.pochota.core.network.safeApiCall
import com.yharim.pochota.features.enciclopedia.data.mapper.toDomain
import com.yharim.pochota.features.enciclopedia.domain.Categoria
import com.yharim.pochota.features.enciclopedia.domain.PaginaPlantas
import com.yharim.pochota.features.enciclopedia.domain.PlantaDetalle
import com.yharim.pochota.features.enciclopedia.domain.PlantaRepository
import javax.inject.Inject

class PlantaRepositoryImpl @Inject constructor(
    private val api: PlantaApi
) : PlantaRepository {

    override suspend fun listarPlantas(
        buscar: String?,
        categoriaId: Int?,
        pagina: Int,
        limite: Int
    ): ApiResult<PaginaPlantas> =
        safeApiCall {
            api.listarPlantas(
                buscar = buscar?.trim()?.takeIf { it.isNotEmpty() },
                categoria = categoriaId,
                page = pagina,
                limit = limite
            )
        }.map { respuesta ->
            PaginaPlantas(
                plantas = respuesta.data.orEmpty().mapNotNull { it.toDomain() },
                pagina = respuesta.pagination?.page ?: pagina,
                limite = respuesta.pagination?.limit ?: limite,
                total = respuesta.pagination?.total ?: 0
            )
        }

    override suspend fun obtenerPlanta(id: Int): ApiResult<PlantaDetalle> {
        val resultado = safeApiCall { api.obtenerPlanta(id) }
        return when (resultado) {
            is ApiResult.Success ->
                resultado.data.data?.toDomain()?.let { ApiResult.Success(it) }
                    ?: ApiResult.Error("Respuesta inválida del servidor.")
            is ApiResult.Error -> resultado
            is ApiResult.Loading -> ApiResult.Loading
        }
    }

    override suspend fun obtenerCategorias(): ApiResult<List<Categoria>> =
        safeApiCall { api.obtenerCategorias() }.map { respuesta ->
            respuesta.data.orEmpty().mapNotNull { it.toDomain() }
        }
}
