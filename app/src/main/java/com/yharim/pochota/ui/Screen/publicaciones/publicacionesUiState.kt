package com.yharim.pochota.ui.Screen.publicaciones

import com.yharim.pochota.ui.Screen.enredadera.AutorPublicacionUiState
import com.yharim.pochota.ui.Screen.enredadera.PublicacionUiState

const val MAX_CARACTERES_COMENTARIO = 500

data class DetallePublicacionUiState(
    val publicacion: PublicacionUiState? = null,
    val comentarios: List<ComentarioUiState> = emptyList(),
    val comentario: String = "",
    val estanCargandoComentarios: Boolean = false,
    val estaEnviandoComentario: Boolean = false,
    val errorCargaComentarios: String? = null,
    val errorComentario: String? = null,
    val errorEnvio: String? = null
) {
    // Contar caracteres Unicode sin contar dos veces los pares de un emoji.
    val longitudComentario: Int get() = comentario.codePointCount(0, comentario.length)
    val puedeEnviarComentario: Boolean
        get() = publicacion != null && comentario.isNotBlank() &&
            longitudComentario <= MAX_CARACTERES_COMENTARIO && !estaEnviandoComentario
}

data class ComentarioUiState(
    val id: Int,
    val publicacionId: Int,
    val autor: AutorPublicacionUiState,
    val texto: String,
    val fechaComentarioTexto: String
)

// TODO(API): recibir la publicación seleccionada del muro, conservando texto e imagen.
// El contrato no documenta GET /publicaciones/:id. No agregar esa ruta por suposición.
// GET /api/v1/publicaciones/:id/comentarios (§5.5) devuelve data[]:
// id, publicacion_id, usuario { id, nombre_usuario, foto_perfil }, comentario,
// fecha_comentario. Mantener el orden cronológico del servidor.
//
// TODO(API): mapear comentario -> texto y formatear fecha_comentario ISO 8601
// según zona horaria/idioma del dispositivo. Decodificar foto_perfil Base64
// fuera del hilo principal, igual que AutorPublicacionUiState en el muro.
//
// TODO(API): POST /api/v1/publicaciones/:id/comentarios (§5.6) envía solamente
// { comentario }. El servidor asigna autor, fecha e ID desde la sesión JWT.
// El contrato no incluye comentarios anidados ni imágenes en comentarios.
