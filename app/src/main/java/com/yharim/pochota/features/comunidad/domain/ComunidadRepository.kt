package com.yharim.pochota.features.comunidad.domain

import com.yharim.pochota.core.network.ApiResult
import kotlinx.coroutines.flow.SharedFlow

interface ComunidadRepository {
    /** Emite cuando se publica o se comenta algo, para que el muro se refresque. */
    val cambios: SharedFlow<Unit>

    suspend fun listarPublicaciones(pagina: Int, limite: Int): ApiResult<PaginaPublicaciones>

    /** Busca en las publicaciones ya cargadas (la API no tiene GET /publicaciones/{id}). */
    fun buscarPublicacion(id: Int): Publicacion?

    suspend fun crearPublicacion(contenido: String, foto: String?): ApiResult<Unit>

    suspend fun listarComentarios(publicacionId: Int): ApiResult<List<Comentario>>

    suspend fun crearComentario(publicacionId: Int, texto: String): ApiResult<Unit>
}
