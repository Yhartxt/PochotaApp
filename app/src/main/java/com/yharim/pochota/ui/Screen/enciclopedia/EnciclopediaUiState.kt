package com.yharim.pochota.ui.Screen.enciclopedia

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.ImageBitmap

/** Estado de presentación. El catálogo real empieza vacío, sin insertar plantas de prueba. */
data class EnciclopediaUiState(
    val plantas: List<PlantaEnciclopediaUiState> = emptyList(),
    val categorias: List<CategoriaEnciclopediaUiState> = emptyList(),
    val busqueda: String = "",
    val categoriaSeleccionadaId: Int? = null,
    val estaCargando: Boolean = false,
    val mensajeError: String? = null,
    val paginaActual: Int = 1,
    val limitePagina: Int = 10,
    val totalPlantas: Int = 0
)

data class CategoriaEnciclopediaUiState(
    val id: Int,
    val nombre: String
)

/** Modelo de tarjeta, separado de los futuros DTO del contrato HTTP. */
data class PlantaEnciclopediaUiState(
    val id: Int,
    val nombreComun: String,
    val nombreCientifico: String,
    val categorias: List<CategoriaEnciclopediaUiState> = emptyList(),
    val descripcion: String? = null,
    val esFavorita: Boolean = false,
    val imagenDecodificada: ImageBitmap? = null,
    @param:DrawableRes val imagenLocal: Int? = null,
    val imagenUrl: String? = null
)

// TODO(API): mapear data[] de GET /api/v1/plantas a estas tarjetas; no fijar su cantidad.
// id, nombre_comun, nombre_cientifico y categorias sí están en el listado (contrato §3.1).
// TODO(API): imagen es una cadena data:image/...;base64,..., NO una URL remota.
// Decodificar/redimensionar fuera del hilo principal y entregar imagenDecodificada.
// imagenLocal se reserva para ejemplos visuales; nunca reemplazar una imagen ausente
// de una planta real con la fotografía de flor de mayo.
//
// TODO(API): el listado NO documenta descripcion; el detalle /plantas/:id sí (§3.2).
// Se deja nullable: ocultarla cuando no esté disponible. Acordar cómo obtenerla
// antes de integrar; no inventar el campo en la respuesta ni hacer una petición
// adicional por cada tarjeta automáticamente.
//
// TODO(API): el listado no incluye esFavorita. Cruzar los IDs con los favoritos
// del usuario autenticado (§4.1); no confundir el ID de Usuario con el de Login.
