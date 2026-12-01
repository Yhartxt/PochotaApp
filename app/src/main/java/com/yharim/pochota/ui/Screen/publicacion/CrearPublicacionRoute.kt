package com.yharim.pochota.ui.Screen.publicacion

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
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
    val context = LocalContext.current
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            viewModel.seleccionarImagen(context.contentResolver, uri)
        }
    }

    CrearPublicacionScreen(
        uiState = viewModel.uiState,
        onContenidoChange = viewModel::actualizarContenido,
        onAgregarImagenClick = {
            photoPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        },
        onQuitarImagenClick = viewModel::quitarImagen,
        onPublicarClick = {
            if (viewModel.validarPublicacion()) {
                viewModel.publicar(context.contentResolver)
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


