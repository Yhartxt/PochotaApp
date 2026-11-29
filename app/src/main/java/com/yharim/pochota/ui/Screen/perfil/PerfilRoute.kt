package com.yharim.pochota.ui.Screen.perfil

import androidx.compose.runtime.Composable

/** Sin parámetro usuarioId: esta ruta siempre representa al usuario de la sesión. */
@Composable
fun PerfilRoute(
    viewModel: PerfilViewModel,
    onGuardarBiografiaValidada: (String) -> Unit,
    onReintentarClick: () -> Unit,
    onVolverClick: () -> Unit
) {
    // TODO(API): el contenedor establece usuario_id desde la sesión y carga su perfil.
    // Nunca usar el ID de un autor de publicaciones/comentarios para abrir esta ruta.
    PerfilScreen(
        uiState = viewModel.uiState,
        onBiografiaChange = viewModel::actualizarBiografia,
        onGuardarClick = {
            if (viewModel.validarBiografia()) {
                // TODO(API): enviar PATCH con SOLO biografia; este evento no confirma éxito.
                onGuardarBiografiaValidada(viewModel.uiState.biografia)
            }
        },
        onReintentarClick = onReintentarClick,
        onVolverClick = onVolverClick
    )
}
