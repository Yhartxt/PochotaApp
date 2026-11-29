package com.yharim.pochota.ui.Screen.inicio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.components.PochotaScaffold

@Composable
fun InicioScreen(
    uiState: InicioUiState,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit,
    onComunidadClick: () -> Unit,
    onPlantaClick: () -> Unit
) {
    val lista = rememberLazyListState()
    val scope = rememberCoroutineScope()

    PochotaScaffold(
        destinoActual = DestinoPrincipal.INICIO,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = { scope.launch { lista.animateScrollToItem(0) } },
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick,
        onComunidadClick = onComunidadClick
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().consumeWindowInsets(innerPadding),
            state = lista,
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding() + 16.dp,
                bottom = innerPadding.calculateBottomPadding() + 16.dp,
                start = 16.dp,
                end = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "encabezado") {
                Column(modifier = Modifier.padding(bottom = 16.dp)) {
                    Text(
                        text = "Tu inicio",
                        color = Color(0xFF216E4E),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Espacio personal",
                        fontSize = 32.sp,
                        lineHeight = 38.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            item(key = "bitacora") {
                TarjetaBitacora(onClick = onBitacoraClick)
            }
            item(key = "favoritos") {
                TarjetaFavoritos(
                    favorita = uiState.favoritaDestacada,
                    onFavoritosClick = onFavoritosClick,
                    onPlantaClick = onPlantaClick
                )
            }
            item(key = "enciclopedia") {
                TarjetaEnciclopedia(onClick = onEnciclopediaClick)
            }
        }
    }
}
