package com.yharim.pochota.ui.Screen.notifiaciones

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.components.PochotaScaffold
import kotlinx.coroutines.launch

@Composable
fun NotificacionesScreen(
    uiState: NotificacionesUiState,
    destinoOrigen: DestinoPrincipal,
    onVolverClick: () -> Unit,
    onReintentarClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit,
    onComunidadClick: () -> Unit
) {
    val lista = rememberLazyListState()
    val scope = rememberCoroutineScope()
    PochotaScaffold(
        destinoActual = destinoOrigen,
        onNotificacionesClick = { scope.launch { lista.animateScrollToItem(0) } },
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick,
        onComunidadClick = onComunidadClick
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).consumeWindowInsets(innerPadding),
            state = lista,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item(key = "encabezado") {
                Column(
                    Modifier.padding(bottom = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TextButton(onClick = onVolverClick) { Text("Volver", color = Color(0xFF216E4E)) }
                    Text("Tus publicaciones", color = Color(0xFF216E4E),
                        fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Text("Notificaciones", fontSize = 30.sp, lineHeight = 36.sp,
                        fontWeight = FontWeight.Bold)
                }
            }
            uiState.mensajeError?.let { error ->
                item(key = "error") {
                    Column {
                        Text(error, color = Color(0xFFB3261E))
                        TextButton(onClick = onReintentarClick, enabled = !uiState.estaCargando) {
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
            if (!uiState.estaCargando && uiState.mensajeError == null && uiState.notificaciones.isEmpty()) {
                item(key = "vacio") {
                    Text(
                        "Aún no tienes notificaciones.",
                        modifier = Modifier.padding(vertical = 24.dp),
                        color = Color(0xFF555555)
                    )
                }
            }
            items(uiState.notificaciones, key = { it.id }, contentType = { "notificacion" }) {
                NotificacionCard(it)
            }
        }
    }
}

/** Surface sin onClick: el aviso no es un botón ni abre la publicación. */
@Composable
private fun NotificacionCard(notificacion: NotificacionUiState) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFFFFF8F8),
        contentColor = Color(0xFF222222),
        border = BorderStroke(1.dp, Color(0xFF222222))
    ) {
        Row(
            Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                painterResource(R.drawable.icono_comentario),
                contentDescription = null,
                modifier = Modifier.size(28.dp)
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    // Si solo llega mensaje, este ya identifica al autor: evitar repetirlo.
                    text = if (!notificacion.textoComentario.isNullOrBlank() &&
                        notificacion.autorComentario.isNotBlank()) {
                        "${notificacion.autorComentario} comentó"
                    } else {
                        "Nuevo comentario"
                    },
                    fontSize = 17.sp,
                    lineHeight = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = notificacion.textoComentario?.takeIf { it.isNotBlank() }
                            ?.let { "“$it”" } ?: notificacion.mensaje,
                        fontSize = 16.sp,
                        lineHeight = 21.sp
                    )
                    Text(notificacion.fechaTexto, color = Color(0xFF777777),
                        fontSize = 14.sp, lineHeight = 19.sp)
                }
            }
        }
    }
}
