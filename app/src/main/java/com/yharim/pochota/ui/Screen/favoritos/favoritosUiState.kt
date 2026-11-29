package com.yharim.pochota.ui.Screen.favoritos

import com.yharim.pochota.ui.Screen.enciclopedia.PlantaEnciclopediaUiState

/** Favoritos del usuario actual. Los datos de ejemplo viven únicamente en previews. */
data class FavoritosUiState(
    val plantas: List<PlantaEnciclopediaUiState> = emptyList(),
    val estaCargando: Boolean = false,
    val mensajeError: String? = null
)

// TODO(API): GET /api/v1/usuarios/:id/favoritos, contrato §4.1.
// Usar el ID de Usuario de la sesión autenticada, no el ID de Login.
// Mapear planta_id -> tarjeta.id; nombre_comun, nombre_cientifico e imagen.
// Cada elemento de esta respuesta tiene esFavorita=true por pertenecer a la lista.
// No obtener los favoritos filtrando solo una página del catálogo de Enciclopedia.
//
// TODO(API): esta respuesta NO incluye descripcion ni categorias.
// Mantener null/emptyList salvo que ya exista información real en la caché de plantas;
// no inventar campos, no copiar información de otra planta ni consultar automáticamente
// una ficha por cada tarjeta. El detalle se carga al abrirla mediante su planta_id.
//
// TODO(API): imagen contiene data:image/...;base64,...; decodificar y reducir
// fuera del hilo principal. imagenLocal queda reservado a ejemplos visuales.
// El contrato no documenta paginación ni filtros en este endpoint.
