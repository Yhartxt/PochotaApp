package com.yharim.pochota.ui.Screen.enredadera

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.components.PochotaScaffold
import kotlinx.coroutines.launch

@Composable
fun EnredaderaScreen(
    uiState: EnredaderaUiState,
    onPublicacionClick: (Int) -> Unit,
    onCrearPublicacionClick: () -> Unit,
    onReintentarClick: () -> Unit,
    onCargarMasClick: () -> Unit,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit
) {
    val lista = rememberLazyListState()
    val scope = rememberCoroutineScope()

    PochotaScaffold(
        destinoActual = DestinoPrincipal.COMUNIDAD,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick,
        onComunidadClick = { scope.launch { lista.animateScrollToItem(0) } }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                state = lista,
                // Espacio inferior para desplazar la última tarjeta por encima del botón +.
                contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 16.dp, bottom = 92.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                item(key = "encabezado") {
                    EncabezadoEnredadera()
                }
                uiState.mensajeError?.let { mensaje ->
                    item(key = "error") {
                        Column {
                            Text(mensaje, color = Color(0xFFB3261E))
                            TextButton(onClick = onReintentarClick, enabled = !uiState.estaCargando) {
                                Text("Reintentar", color = Color(0xFF216E4E))
                            }
                        }
                    }
                }
                if (!uiState.estaCargando && uiState.mensajeError == null && uiState.publicaciones.isEmpty()) {
                    item(key = "vacio") {
                        Text(
                            "Aún no hay publicaciones. Usa el botón + para compartir con el jardín.",
                            modifier = Modifier.padding(12.dp),
                            color = Color(0xFF517C65),
                            lineHeight = 22.sp
                        )
                    }
                }
                items(uiState.publicaciones, key = { it.id }, contentType = { "publicacion" }) { publicacion ->
                    PublicacionCard(publicacion = publicacion, onPublicacionClick = onPublicacionClick)
                }
                if (uiState.estaCargando) {
                    item(key = "cargando") {
                        Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = Color(0xFF216E4E))
                        }
                    }
                } else if (uiState.mensajeError == null && uiState.publicaciones.size < uiState.totalPublicaciones) {
                    item(key = "cargarMas") {
                        TextButton(onClick = onCargarMasClick, modifier = Modifier.fillMaxWidth()) {
                            Text("Cargar más publicaciones", color = Color(0xFF216E4E))
                        }
                    }
                }
            }
            Surface(
                onClick = onCrearPublicacionClick,
                modifier = Modifier.align(Alignment.BottomEnd).padding(12.dp)
                    .semantics { role = Role.Button },
                shape = RoundedCornerShape(10.dp),
                color = Color.White
            ) {
                Box(modifier = Modifier.size(64.dp), contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(R.drawable.icono_publicacion),
                        contentDescription = "Crear publicación",
                        tint = Color(0xFF222222),
                        modifier = Modifier.size(56.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun EncabezadoEnredadera() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFFFF8F8),
        contentColor = Color.Black,
        border = BorderStroke(1.dp, Color(0xFF999999))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    "Bienvenido a Enredadera",
                    fontSize = 21.sp,
                    lineHeight = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Aquí te puedes comunicar con todo el jardín.",
                    fontSize = 15.sp,
                    lineHeight = 20.sp,
                    color = Color(0xFF517C65)
                )
            }
            Icon(
                painter = painterResource(R.drawable.icono_comunidad),
                contentDescription = null,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}
