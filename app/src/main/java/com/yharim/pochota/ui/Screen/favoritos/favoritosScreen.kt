package com.yharim.pochota.ui.Screen.favoritos

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R
import com.yharim.pochota.ui.Screen.enciclopedia.PlantaEnciclopediaCard
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.components.PochotaScaffold
import kotlinx.coroutines.launch

/** CU-08 / HU-06. Solo presenta favoritos; la carga y las altas/bajas van fuera de la vista. */
@Composable
fun FavoritosScreen(
    uiState: FavoritosUiState,
    onPlantaClick: (Int) -> Unit,
    onReintentarClick: () -> Unit,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onComunidadClick: () -> Unit
) {
    val lista = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val favoritas = uiState.plantas.filter { it.esFavorita }

    PochotaScaffold(
        destinoActual = DestinoPrincipal.FAVORITOS,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = { scope.launch { lista.animateScrollToItem(0) } },
        onComunidadClick = onComunidadClick
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
            state = lista,
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                horizontal = 16.dp, vertical = 12.dp
            ),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item(key = "encabezado") {
                EncabezadoFavoritos()
            }
            uiState.mensajeError?.let { mensaje ->
                item(key = "error") {
                    Column {
                        Text(mensaje, color = Color(0xFFB3261E))
                        TextButton(
                            onClick = onReintentarClick,
                            enabled = !uiState.estaCargando
                        ) {
                            Text("Reintentar", color = Color(0xFF216E4E))
                        }
                    }
                }
            }
            if (uiState.estaCargando) {
                item(key = "cargando") {
                    Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFF216E4E))
                    }
                }
            }
            if (!uiState.estaCargando && uiState.mensajeError == null && favoritas.isEmpty()) {
                item(key = "vacio") {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.icono_favoritos),
                            contentDescription = null,
                            tint = Color(0xFF216E4E),
                            modifier = Modifier.size(40.dp)
                        )
                        Text("Aún no tienes plantas favoritas.", fontWeight = FontWeight.Bold)
                        Text(
                            "Toca el corazón de una planta en la enciclopedia para guardarla aquí.",
                            color = Color(0xFF517C65),
                            lineHeight = 22.sp
                        )
                    }
                }
            }
            items(favoritas, key = { it.id }, contentType = { "planta" }) { planta ->
                // Misma tarjeta de Enciclopedia. Quitar favorito se realiza en el detalle.
                PlantaEnciclopediaCard(planta = planta, onPlantaClick = onPlantaClick)
            }
        }
    }
}

@Composable
private fun EncabezadoFavoritos() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFFFF8F8),
        contentColor = Color.Black,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFF999999))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Favoritos", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Icon(
                    painter = painterResource(R.drawable.icono_favoritos),
                    contentDescription = null,
                    modifier = Modifier.size(26.dp)
                )
            }
            Text(
                "Mira las plantas que más te gusten o las que más te interesen.",
                color = Color(0xFF517C65),
                fontSize = 16.sp,
                lineHeight = 21.sp
            )
        }
    }
}
