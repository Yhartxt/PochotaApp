package com.yharim.pochota.ui.Screen.publicacion

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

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
    // Solo se entrega el resolver de la aplicación, nunca una Activity al ViewModel.
    val resolver = LocalContext.current.applicationContext.contentResolver
    val selectorImagen = rememberLauncherForActivityResult(PickVisualMedia()) { uri ->
        if (uri != null) viewModel.seleccionarImagen(uri, resolver)
    }
    CrearPublicacionScreen(
        uiState = viewModel.uiState,
        onContenidoChange = viewModel::actualizarContenido,
        onAgregarImagenClick = {
            selectorImagen.launch(PickVisualMediaRequest(PickVisualMedia.ImageOnly))
        },
        onQuitarImagenClick = viewModel::quitarImagen,
        onPublicarClick = {
            if (viewModel.validarPublicacion()) {
                // TODO(API): conectar aquí el envío real. Este callback no confirma éxito.
                onPublicarValidado(viewModel.uiState)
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
