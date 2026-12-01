package com.yharim.pochota.features.comunidad.data

import com.yharim.pochota.core.session.LimpiableAlCerrarSesion
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.network.map
import com.yharim.pochota.core.network.safeApiCall
import com.yharim.pochota.features.comunidad.data.dto.ComentarioRequestDto
import com.yharim.pochota.features.comunidad.data.dto.PublicacionRequestDto
import com.yharim.pochota.features.comunidad.data.mapper.toDomain
import com.yharim.pochota.features.comunidad.domain.Comentario
import com.yharim.pochota.features.comunidad.domain.ComunidadRepository
import com.yharim.pochota.features.comunidad.domain.PaginaPublicaciones
import com.yharim.pochota.features.comunidad.domain.Publicacion
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

@Singleton
class ComunidadRepositoryImpl @Inject constructor(
    private val api: ComunidadApi
) : ComunidadRepository, LimpiableAlCerrarSesion {

    override fun limpiarAlCerrarSesion() {
        cache.clear()
    }

    private val cache = ConcurrentHashMap<Int, Publicacion>()

    private val _cambios = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    override val cambios: SharedFlow<Unit> = _cambios.asSharedFlow()

    override suspend fun listarPublicaciones(
        pagina: Int,
        limite: Int
    ): ApiResult<PaginaPublicaciones> =
        safeApiCall { api.listar(pagina, limite) }.map { respuesta ->
            val publicaciones = respuesta.data.orEmpty().mapNotNull { it.toDomain() }
            publicaciones.forEach { cache[it.id] = it }
            PaginaPublicaciones(
                publicaciones = publicaciones,
                pagina = respuesta.pagination?.page ?: pagina,
                limite = respuesta.pagination?.limit ?: limite,
                total = respuesta.pagination?.total ?: 0
            )
        }

    override fun buscarPublicacion(id: Int): Publicacion? = cache[id]

    override suspend fun crearPublicacion(contenido: String, foto: String?): ApiResult<Unit> {
        val resultado = safeApiCall { api.crear(PublicacionRequestDto(contenido, foto)) }
        return when (resultado) {
            is ApiResult.Success -> {
                _cambios.tryEmit(Unit)
                ApiResult.Success(Unit)
            }
            is ApiResult.Error -> resultado
            is ApiResult.Loading -> ApiResult.Loading
        }
    }

    override suspend fun listarComentarios(publicacionId: Int): ApiResult<List<Comentario>> =
        safeApiCall { api.comentarios(publicacionId) }.map { respuesta ->
            respuesta.data.orEmpty().mapNotNull { it.toDomain() }
        }

    override suspend fun crearComentario(publicacionId: Int, texto: String): ApiResult<Unit> {
        val resultado = safeApiCall { api.comentar(publicacionId, ComentarioRequestDto(texto)) }
        return when (resultado) {
            is ApiResult.Success -> {
                _cambios.tryEmit(Unit)
                ApiResult.Success(Unit)
            }
            is ApiResult.Error -> resultado
            is ApiResult.Loading -> ApiResult.Loading
        }
    }
}
