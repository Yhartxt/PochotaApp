package com.yharim.pochota.ui.Screen.publicaciones

import androidx.compose.runtime.Composable

/** Adaptador para la futura navegación real, sin llamadas HTTP todavía. */
@Composable
fun DetallePublicacionRoute(
    viewModel: DetallePublicacionViewModel,
    onComentarioValidado: (publicacionId: Int, comentario: String) -> Unit,
    onReintentarComentariosClick: () -> Unit,
    onVolverClick: () -> Unit,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit
) {
    // El contenedor llama seleccionarPublicacion al abrir el destino, no en cada recomposición.
    DetallePublicacionScreen(
        uiState = viewModel.uiState,
        onComentarioChange = viewModel::actualizarComentario,
        onEnviarComentarioClick = {
            if (viewModel.validarComentario()) {
                val estado = viewModel.uiState
                estado.publicacion?.let {
                    // TODO(API): conectar al envío real. No limpiar el campo desde este callback.
                    onComentarioValidado(it.id, estado.comentario)
                }
            }
        },
        onReintentarComentariosClick = onReintentarComentariosClick,
        onVolverClick = onVolverClick,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick
    )
}
