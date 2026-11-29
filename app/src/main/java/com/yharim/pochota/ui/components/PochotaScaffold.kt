package com.yharim.pochota.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.yharim.pochota.ui.Screen.inicio.InicioBottomBar
import com.yharim.pochota.ui.Screen.inicio.InicioTopBar

/**
 * Barras compartidas por las pantallas principales.
 * PochotaApp ya aplica los espacios de las barras del sistema y del teclado.
 * El contenido debe aplicar innerPadding para respetar las barras de esta estructura.
 */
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
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White,
        contentColor = Color.Black,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            InicioTopBar(
                onNotificacionesClick = onNotificacionesClick,
                onPerfilClick = onPerfilClick
            )
        },
        bottomBar = {
            InicioBottomBar(
                destinoActual = destinoActual,
                onInicioClick = onInicioClick,
                onBitacoraClick = onBitacoraClick,
                onEnciclopediaClick = onEnciclopediaClick,
                onFavoritosClick = onFavoritosClick,
                onComunidadClick = onComunidadClick
            )
        },
        content = content
    )
}
