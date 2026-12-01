package com.yharim.pochota.ui.Screen.enredadera

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.ImageBitmap

/** Muro general de la comunidad. Sin publicaciones ficticias en producción. */
data class EnredaderaUiState(
    val publicaciones: List<PublicacionUiState> = emptyList(),
    val estaCargando: Boolean = false,
    val mensajeError: String? = null,
    val paginaActual: Int = 1,
    val limitePagina: Int = 10,
    val totalPublicaciones: Int = 0
)

data class AutorPublicacionUiState(
    val id: Int,
    val nombreUsuario: String,
    val fotoDecodificada: ImageBitmap? = null,
    @param:DrawableRes val fotoLocal: Int? = null,
    val fotoUrl: String? = null
)

/** Presentación del listado, separada de los futuros DTO. */
data class PublicacionUiState(
    val id: Int,
    val autor: AutorPublicacionUiState,
    val contenido: String,
    val fechaPublicacionTexto: String,
    val titulo: String? = null,
    val imagenDecodificada: ImageBitmap? = null,
    @param:DrawableRes val imagenLocal: Int? = null,
    val totalComentarios: Int = 0,
    val imagenUrl: String? = null
)

// TODO(API): GET /api/v1/publicaciones, contrato §5.1 / CU-10.
// Mapear data[].id, usuario.id, usuario.nombre_usuario, titulo, contenido,
// foto_publicacion, total_comentarios y fecha_publicacion.
// El título y la fotografía son opcionales; no inventar un título si no existe.
// totalComentarios queda disponible para la próxima vista de la publicación.
//
// TODO(API): usuario.foto_perfil y foto_publicacion son Base64, no URLs.
// Decodificar y redimensionar fuera del hilo principal. Los recursos locales
// son exclusivos de previews. Sin avatar, la vista muestra el icono de perfil.
//
// TODO(API): convertir fecha_publicacion (ISO 8601, UTC) a la zona horaria del
// dispositivo y formatearla para su idioma antes de entregar fechaPublicacionTexto.
// No usar la fecha del teléfono como fecha de una publicación del servidor.
// Mapear pagination.page/limit/total y conservar el orden del servidor (más recientes primero).
