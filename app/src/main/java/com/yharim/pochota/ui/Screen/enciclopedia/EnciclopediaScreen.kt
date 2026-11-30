package com.yharim.pochota.ui.Screen.enciclopedia

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.components.PochotaScaffold
import kotlinx.coroutines.launch

/**
 * HU-04, HU-05 y HU-06: listado, controles de búsqueda/categorías y acceso a favoritos.
 */
@Composable
fun EnciclopediaScreen(
    uiState: EnciclopediaUiState,
    onBusquedaChange: (String) -> Unit,
    onCategoriaChange: (Int?) -> Unit,
    onPlantaClick: (Int) -> Unit,
    onFavoritoClick: (Int) -> Unit,
    onCargarMas: () -> Unit = {},
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onFavoritosClick: () -> Unit,
    onComunidadClick: () -> Unit
) {
    val lista = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val cercaDelFinal by remember {
        derivedStateOf {
            val info = lista.layoutInfo
            val ultimo = info.visibleItemsInfo.lastOrNull()?.index ?: 0
            info.totalItemsCount > 0 && ultimo >= info.totalItemsCount - 3
        }
    }

    LaunchedEffect(cercaDelFinal, uiState.plantas.size) {
        if (cercaDelFinal) onCargarMas()
    }

    PochotaScaffold(
        destinoActual = DestinoPrincipal.ENCICLOPEDIA,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = { scope.launch { lista.animateScrollToItem(0) } },
        onFavoritosClick = onFavoritosClick,
        onComunidadClick = onComunidadClick
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().consumeWindowInsets(innerPadding),
                state = lista,
                contentPadding = PaddingValues(
                    top = innerPadding.calculateTopPadding() + 16.dp,
                    bottom = innerPadding.calculateBottomPadding() + 88.dp,
                    start = 16.dp,
                    end = 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item(key = "encabezado") {
                    Column(
                        modifier = Modifier.padding(bottom = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Bienvenido a la enciclopedia de Pochota",
                            fontSize = 22.sp,
                            lineHeight = 26.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Mira todas nuestras plantas registradas e investiga " +
                                "más sobre ellas en este lugar.",
                            color = Color(0xFF517C65),
                            fontSize = 16.sp,
                            lineHeight = 20.sp
                        )
                    }
                }

                uiState.mensajeError?.let { mensaje ->
                    item(key = "error") {
                        Text(
                            text = mensaje,
                            color = Color(0xFFB3261E),
                            modifier = Modifier.padding(vertical = 12.dp)
                        )
                    }
                }

                if (!uiState.estaCargando && uiState.mensajeError == null && uiState.plantas.isEmpty()) {
                    item(key = "vacio") {
                        Text(
                            text = if (uiState.busqueda.isNotBlank() || uiState.categoriaSeleccionadaId != null) {
                                "No hay plantas que coincidan con la búsqueda."
                            } else {
                                "No hay plantas para mostrar."
                            },
                            color = Color(0xFF555555),
                            modifier = Modifier.padding(vertical = 24.dp)
                        )
                    }
                }

                items(
                    items = uiState.plantas,
                    key = { planta -> planta.id },
                    contentType = { "planta" }
                ) { planta ->
                    PlantaEnciclopediaCard(
                        planta = planta,
                        onPlantaClick = onPlantaClick,
                        onFavoritoClick = onFavoritoClick
                    )
                }

                if (uiState.estaCargando) {
                    item(key = "cargando") {
                        Box(
                            modifier = Modifier.fillMaxWidth().padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = Color(0xFF216E4E))
                        }
                    }
                }
            }

            EnciclopediaFiltros(
                uiState = uiState,
                onBusquedaChange = onBusquedaChange,
                onCategoriaChange = onCategoriaChange,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(
                        start = 16.dp,
                        end = 16.dp,
                        bottom = innerPadding.calculateBottomPadding() + 12.dp
                    )
            )
        }
    }
}
