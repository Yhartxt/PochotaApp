package com.yharim.pochota.ui.Screen.publicaciones

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.components.PochotaScaffold

@Composable
fun DetallePublicacionScreen(
    uiState: DetallePublicacionUiState,
    onComentarioChange: (String) -> Unit,
    onEnviarComentarioClick: () -> Unit,
    onReintentarComentariosClick: () -> Unit,
    onVolverClick: () -> Unit,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit
) {
    PochotaScaffold(
        destinoActual = DestinoPrincipal.COMUNIDAD,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick,
        onComunidadClick = onVolverClick
    ) { innerPadding ->
        // El padre PochotaApp ya consume el IME. La lista usa el espacio restante;
        // el campo queda fuera de ella para no tapar el último comentario.
        Column(
            Modifier.fillMaxSize().padding(innerPadding).consumeWindowInsets(innerPadding)
        ) {
            key(uiState.publicacion?.id) {
                val lista = rememberLazyListState()
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    state = lista,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item(key = "volver") {
                        TextButton(onClick = onVolverClick) {
                            Text("Volver", color = Color(0xFF216E4E))
                        }
                    }
                    val publicacion = uiState.publicacion
                    if (publicacion != null) {
                        item(key = "publicacion") { PublicacionCompleta(publicacion) }
                        if (uiState.estanCargandoComentarios) {
                            item(key = "cargando") {
                                Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                                    CircularProgressIndicator(color = Color(0xFF216E4E))
                                }
                            }
                        }
                        uiState.errorCargaComentarios?.let { error ->
                            item(key = "errorCarga") {
                                Column {
                                    Text(error, color = Color(0xFFB3261E))
                                    TextButton(
                                        onClick = onReintentarComentariosClick,
                                        enabled = !uiState.estanCargandoComentarios
                                    ) { Text("Reintentar", color = Color(0xFF216E4E)) }
                                }
                            }
                        }
                        val comentarios = uiState.comentarios.filter { it.publicacionId == publicacion.id }
                        if (comentarios.isEmpty() && !uiState.estanCargandoComentarios &&
                            uiState.errorCargaComentarios == null) {
                            item(key = "vacio") {
                                Text("Todavía no hay comentarios. Sé el primero en comentar.",
                                    modifier = Modifier.padding(12.dp), color = Color(0xFF517C65))
                            }
                        }
                        items(comentarios, key = { it.id }, contentType = { "comentario" }) {
                            ComentarioBurbuja(it)
                        }
                    } else {
                        item(key = "sinPublicacion") {
                            Text("No hay una publicación seleccionada.", modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            }
            CampoComentario(uiState, onComentarioChange, onEnviarComentarioClick)
        }
    }
}

@Composable
private fun CampoComentario(
    estado: DetallePublicacionUiState,
    onComentarioChange: (String) -> Unit,
    onEnviarClick: () -> Unit
) {
    val error = estado.errorComentario ?: if (estado.longitudComentario > MAX_CARACTERES_COMENTARIO) {
        "El comentario no puede superar los 500 caracteres."
    } else null
    Surface(color = Color.White) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
            estado.errorEnvio?.let {
                Text(it, color = Color(0xFFB3261E), modifier = Modifier.padding(bottom = 6.dp))
            }
            OutlinedTextField(
                value = estado.comentario,
                onValueChange = onComentarioChange,
                modifier = Modifier.fillMaxWidth(),
                enabled = estado.publicacion != null && !estado.estaEnviandoComentario,
                placeholder = { Text("Agrega un comentario", fontSize = 14.sp) },
                shape = RoundedCornerShape(28.dp),
                maxLines = 3,
                isError = error != null,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = {
                    if (estado.puedeEnviarComentario) onEnviarClick()
                }),
                trailingIcon = {
                    IconButton(onClick = onEnviarClick, enabled = estado.puedeEnviarComentario) {
                        if (estado.estaEnviandoComentario) {
                            CircularProgressIndicator(Modifier.size(22.dp), strokeWidth = 2.dp,
                                color = Color(0xFF216E4E))
                        } else {
                            Icon(
                                painterResource(R.drawable.icono_enviar_comentario),
                                contentDescription = "Enviar comentario",
                                modifier = Modifier.size(24.dp),
                                tint = if (estado.puedeEnviarComentario) Color(0xFF184D3B) else Color(0xFF999999)
                            )
                        }
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color(0xFF171717),
                    unfocusedTextColor = Color(0xFF171717),
                    focusedBorderColor = Color(0xFF216E4E),
                    unfocusedBorderColor = Color(0xFFCCCCCC),
                    cursorColor = Color(0xFF216E4E)
                )
            )
            if (error != null) Text(error, color = Color(0xFFB3261E), fontSize = 12.sp)
            if (estado.comentario.isNotEmpty()) {
                Text(
                    "${estado.longitudComentario}/$MAX_CARACTERES_COMENTARIO",
                    modifier = Modifier.align(Alignment.End),
                    color = if (error != null) Color(0xFFB3261E) else Color(0xFF555555),
                    fontSize = 12.sp
                )
            }
        }
    }
}
