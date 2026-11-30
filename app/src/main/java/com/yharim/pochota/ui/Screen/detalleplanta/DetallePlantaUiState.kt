package com.yharim.pochota.ui.Screen.detalleplanta

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.ImageBitmap
import com.yharim.pochota.ui.Screen.enciclopedia.CategoriaEnciclopediaUiState

/** Una misma ficha para Enciclopedia y Favoritos. No contiene JWT ni datos de sesión. */
data class DetallePlantaUiState(
    val plantaId: Int? = null,
    val planta: FichaPlantaUiState? = null,
    val estaCargando: Boolean = false,
    val mensajeError: String? = null,
    val actualizandoFavorito: Boolean = false,
    val errorFavorito: String? = null
)

/** Modelo de presentación de GET /api/v1/plantas/:id (contrato §3.2). */
data class FichaPlantaUiState(
    val id: Int,
    val nombreComun: String,
    val nombreCientifico: String,
    val descripcion: String? = null,
    val habitat: String? = null,
    val recomendaciones: String? = null,
    val categorias: List<CategoriaEnciclopediaUiState> = emptyList(),
    val esFavorita: Boolean = false,
    val imagenDecodificada: ImageBitmap? = null,
    @param:DrawableRes val imagenLocal: Int? = null,
    val imagenUrl: String? = null
)

// TODO(API): mapear data.id, nombre_comun, nombre_cientifico, descripcion,
// habitat, recomendaciones y categorias desde la respuesta del detalle.
// No construir una ficha completa a partir del listado: le faltan campos.
// TODO(API): imagen es Base64 con prefijo data:image/...;base64,..., no una URL.
// Decodificar y reducir su tamaño fuera del hilo principal. imagenLocal es solo
// para previews; nunca usar flor_mayo como sustituto de otra planta sin imagen.
// TODO(API): esFavorita se obtiene de los favoritos del usuario autenticado,
// no de la respuesta del detalle. Compartir su estado con ambos listados.
