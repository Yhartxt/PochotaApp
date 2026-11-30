package com.yharim.pochota.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import com.yharim.pochota.core.ui.components.PochotaScaffold as CorePochotaScaffold

@Composable
fun PochotaScaffold(
    destinoActual: DestinoPrincipal,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit,
    onComunidadClick: () -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    CorePochotaScaffold(
        destinoActual = destinoActual,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick,
        onComunidadClick = onComunidadClick,
        content = content
    )
}
