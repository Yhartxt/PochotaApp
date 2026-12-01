package com.yharim.pochota.ui.Screen.perfil

import androidx.compose.runtime.Composable
import com.yharim.pochota.features.perfil.ui.PerfilViewModel

/** Sin parámetro usuarioId: esta ruta siempre representa al usuario de la sesión. */
@Composable
fun PerfilRoute(
    viewModel: PerfilViewModel,
    onReintentarClick: () -> Unit,
    onCerrarSesionClick: () -> Unit,
    onVolverClick: () -> Unit
) {
    // TODO(API): el contenedor establece usuario_id desde la sesión y carga su perfil.
    // Nunca usar el ID de un autor de publicaciones/comentarios para abrir esta ruta.
    PerfilScreen(
        uiState = viewModel.uiState,
        onBiografiaChange = viewModel::actualizarBiografia,
        onGuardarClick = {
            if (viewModel.validarBiografia()) {
                viewModel.guardarBiografia()
            }
        },
        onReintentarClick = onReintentarClick,
        onCerrarSesionClick = onCerrarSesionClick,
        onVolverClick = onVolverClick
    )
}

