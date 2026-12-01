package com.yharim.pochota.ui.Screen.publicacion

import androidx.compose.runtime.Composable

/**
 * Contenedor para la futura navegación real. El ViewModel se conserva en el destino.
 * Photo Picker selecciona una imagen sin pedir acceso general a la galería.
 * https://developer.android.com/training/data-storage/shared/photo-picker
 */
@Composable
fun CrearPublicacionRoute(
    viewModel: CrearPublicacionViewModel,
    onPublicarValidado: (CrearPublicacionUiState) -> Unit,
    onVolverClick: () -> Unit,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit
) {
    CrearPublicacionScreen(
        uiState = viewModel.uiState,
        onContenidoChange = viewModel::actualizarContenido,
        onAgregarImagenClick = viewModel::imagenNoDisponible,
        onQuitarImagenClick = viewModel::quitarImagen,
        onPublicarClick = {
            if (viewModel.validarPublicacion()) {
                viewModel.publicar()
            }
        },
        onVolverClick = onVolverClick,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick
    )
}

