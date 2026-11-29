package com.yharim.pochota.ui.Screen.publicaciones

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.yharim.pochota.ui.Screen.enredadera.PublicacionUiState

class DetallePublicacionViewModel : ViewModel() {
    var uiState by mutableStateOf(DetallePublicacionUiState())
        private set

    fun seleccionarPublicacion(publicacion: PublicacionUiState) {
        uiState = if (uiState.publicacion?.id == publicacion.id) {
            uiState.copy(publicacion = publicacion)
        } else {
            // No mezclar comentarios ni borradores entre publicaciones distintas.
            DetallePublicacionUiState(publicacion = publicacion)
        }
        // TODO(API): cargar los comentarios del ID seleccionado, sin repetir cargas
        // por recomposición. Cancelar la carga anterior al cambiar de publicación.
    }

    fun actualizarComentario(texto: String) {
        if (uiState.estaEnviandoComentario) return
        uiState = uiState.copy(comentario = texto, errorComentario = null, errorEnvio = null)
    }

    /** Validación local: no inserta comentarios ni simula un envío exitoso. */
    fun validarComentario(): Boolean {
        if (uiState.estaEnviandoComentario) return false
        val error = when {
            uiState.publicacion == null -> "Abre una publicación para comentar."
            uiState.comentario.isBlank() -> "Escribe un comentario."
            uiState.longitudComentario > MAX_CARACTERES_COMENTARIO ->
                "El comentario no puede superar los 500 caracteres."
            else -> null
        }
        uiState = uiState.copy(errorComentario = error)
        return error == null
    }

    fun actualizarComentariosConfirmados(
        publicacionId: Int,
        comentarios: List<ComentarioUiState>
    ) {
        // Descartar respuestas de una publicación que ya no está abierta.
        if (uiState.publicacion?.id != publicacionId) return
        uiState = uiState.copy(
            comentarios = comentarios.filter { it.publicacionId == publicacionId }.distinctBy { it.id },
            estanCargandoComentarios = false,
            errorCargaComentarios = null
        )
    }

    fun limpiarAlCerrarSesion() {
        uiState = DetallePublicacionUiState()
        // TODO(API): cancelar cargas y envíos antes de limpiar la sesión.
    }

    // TODO(API): inyectar Repository. GET /publicaciones/:id/comentarios (§5.5)
    // controla estanCargandoComentarios y errorCargaComentarios. Una lista vacía
    // es válida. Un error no debe borrar los comentarios ya cargados.
    //
    // TODO(API): tras validarComentario(), enviar POST /publicaciones/:id/comentarios
    // { comentario: uiState.comentario }. Capturar ID y texto antes de enviar.
    // Activar estaEnviandoComentario durante la petición para impedir duplicados.
    // SOLO tras 201: limpiar el campo, recargar comentarios y actualizar el contador
    // en Enredadera. La respuesta POST trae usuario_id, no el objeto usuario del GET.
    // No crear un comentario local como si ya hubiese sido confirmado.
    // Ante error preservar el borrador, finalizar carga y mostrar errorEnvio.
    // 400: validación; 401: sesión; 404: publicación ya no disponible.
    // Descartar respuestas de una sesión/publicación anterior.
    //
    // Las notificaciones las genera el backend; esta vista no crea ni envía push.
}
