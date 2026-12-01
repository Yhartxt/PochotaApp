package com.yharim.pochota.features.notificaciones.ui

import androidx.compose.runtime.Composable
import com.yharim.pochota.core.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.Screen.notifiaciones.NotificacionesScreen

@Composable
fun NotificacionesRoute(
    viewModel: NotificacionesViewModel,
    onVolverClick: () -> Unit,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit,
    onComunidadClick: () -> Unit
) {
    NotificacionesScreen(
        uiState = viewModel.uiState,
        destinoOrigen = DestinoPrincipal.INICIO,
        onVolverClick = onVolverClick,
        onReintentarClick = viewModel::reintentar,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick,
        onComunidadClick = onComunidadClick
    )
}
