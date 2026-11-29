package com.yharim.pochota.ui.Screen.notifiaciones

data class NotificacionesUiState(
    val notificaciones: List<NotificacionUiState> = emptyList(),
    val estaCargando: Boolean = false,
    val mensajeError: String? = null
)

/** Aviso informativo. Sus IDs relacionan los datos; no son destinos de navegación. */
data class NotificacionUiState(
    val id: Int,
    val comentarioId: Int,
    val publicacionId: Int,
    val autorComentario: String,
    val mensaje: String,
    val fechaTexto: String,
    val leida: Boolean = false,
    val textoComentario: String? = null
)

// TODO(API): GET /api/v1/usuarios/:id/notificaciones, contrato §2.4.
// :id es el ID de Usuario destinatario de la sesión, no el de Login ni el autor.
// Mapear data[].id, comentario_id, publicacion_id, autor_comentario, mensaje,
// leida y fecha_notificacion. autor_comentario YA contiene el nombre del autor.
// No existe autor_id en esta respuesta: no confundirlo con comentario_id.
//
// TODO(API): textoComentario NO es un campo de esta respuesta. Solo completarlo
// si se dispone del comentario real asociado por comentario_id/publicacion_id;
// si no, la tarjeta muestra mensaje tal como lo devuelve la API.
// No separar mensaje por comillas ni por el nombre de usuario: su formato no es
// un contrato de datos. No hacer automáticamente una consulta por cada aviso.
//
// TODO(API): convertir fecha_notificacion ISO 8601 a una fecha relativa localizada
// ("Hace 5 min", "Ayer", etc.) o fecha absoluta según corresponda. Actualizar esas
// etiquetas al refrescar/reabrir, sin guardar textos de ejemplo como fechas reales.
// Conservar el orden del servidor: más reciente primero. No hay paginación documentada.
// leida se conserva sin modificar: no se documenta un endpoint para marcarla.
