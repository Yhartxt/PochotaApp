package com.yharim.pochota.ui.Screen.publicacion

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R
import com.yharim.pochota.ui.Screen.enredadera.AutorPublicacionUiState
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.components.PochotaScaffold

/** Formulario de creación. El selector y el envío se coordinan fuera de la vista. */
@Composable
fun CrearPublicacionScreen(
    uiState: CrearPublicacionUiState,
    onContenidoChange: (String) -> Unit,
    onAgregarImagenClick: () -> Unit,
    onQuitarImagenClick: () -> Unit,
    onPublicarClick: () -> Unit,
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
        // PochotaApp ya aplica imePadding; aquí solo se consumen las barras compartidas.
        // El formulario se desplaza cuando el teclado reduce el espacio disponible.
        Column(
            Modifier.fillMaxSize().padding(innerPadding)
                .consumeWindowInsets(innerPadding).verticalScroll(rememberScrollState())
        ) {
            Surface(color = Color(0xFFFFF8F8), contentColor = Color(0xFF171717)) {
                Column(
                    Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFFFF8F8),
                            border = BorderStroke(1.dp, Color(0xFF999999))
                        ) {
                            AutorDelBorrador(uiState.autor)
                        }
                        TextButton(onClick = onVolverClick, enabled = !uiState.estaPublicando) {
                            Text("Volver", color = Color(0xFF216E4E))
                        }
                    }
                    TextField(
                        value = uiState.contenido,
                        onValueChange = onContenidoChange,
                        enabled = !uiState.estaPublicando,
                        modifier = Modifier.fillMaxWidth().heightIn(min = 200.dp),
                        textStyle = TextStyle(fontSize = 18.sp, lineHeight = 25.sp),
                        placeholder = {
                            Text(
                                "Escribe una nueva publicación…",
                                color = Color(0xFF216E4E),
                                fontSize = 23.sp,
                                lineHeight = 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        isError = uiState.errorContenido != null,
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent,
                            errorContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            disabledIndicatorColor = Color.Transparent,
                            errorIndicatorColor = Color.Transparent,
                            focusedTextColor = Color(0xFF171717),
                            unfocusedTextColor = Color(0xFF171717),
                            cursorColor = Color(0xFF216E4E)
                        )
                    )
                    uiState.errorContenido?.let { Text(it, color = Color(0xFFB3261E)) }
                    val imagen = uiState.imagenVistaPrevia
                    val recurso = uiState.imagenLocal
                    if (imagen != null || recurso != null) {
                        val modificador = Modifier.fillMaxWidth().aspectRatio(1.5f)
                            .clip(RoundedCornerShape(12.dp))
                        if (imagen != null) {
                            Image(
                                bitmap = imagen,
                                contentDescription = "Imagen adjunta",
                                modifier = modificador,
                                contentScale = androidx.compose.ui.layout.ContentScale.Fit
                            )
                        } else if (recurso != null) {
                            Image(
                                painter = painterResource(recurso),
                                contentDescription = "Imagen adjunta",
                                modifier = modificador,
                                contentScale = androidx.compose.ui.layout.ContentScale.Fit
                            )
                        }
                        TextButton(
                            onClick = onQuitarImagenClick,
                            enabled = !uiState.estaPublicando
                        ) { Text("Quitar imagen", color = Color(0xFF216E4E)) }
                    }
                    if (uiState.estaPreparandoImagen) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CircularProgressIndicator(Modifier.size(24.dp), color = Color(0xFF216E4E))
                            Text("Preparando imagen…")
                        }
                    }
                    uiState.errorImagen?.let { Text(it, color = Color(0xFFB3261E)) }
                    uiState.mensajeError?.let { Text(it, color = Color(0xFFB3261E)) }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onAgregarImagenClick,
                            enabled = !uiState.estaPublicando && !uiState.estaPreparandoImagen,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.icono_imagenagregar),
                                contentDescription = if (imagen != null || recurso != null) {
                                    "Reemplazar imagen"
                                } else {
                                    "Agregar imagen"
                                },
                                modifier = Modifier.size(28.dp),
                                tint = Color(0xFF222222)
                            )
                        }
                        Spacer(Modifier.weight(1f))
                        Button(
                            onClick = onPublicarClick,
                            enabled = uiState.puedePublicar,
                            modifier = Modifier.widthIn(min = 150.dp).heightIn(min = 48.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF184D3B),
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                if (uiState.estaPublicando) "Publicando…" else "Publicar",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
            HorizontalDivider(color = Color(0xFF999999))
        }
    }
}

@Composable
private fun AutorDelBorrador(autor: AutorPublicacionUiState?) {
    Row(
        Modifier.padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            Modifier.size(36.dp).clip(CircleShape).background(Color(0xFFD9E8D6)),
            contentAlignment = Alignment.Center
        ) {
            val imagen = autor?.fotoDecodificada
            val recurso = autor?.fotoLocal
            when {
                imagen != null -> Image(imagen, null, Modifier.fillMaxSize(),
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop)
                recurso != null -> Image(painterResource(recurso), null, Modifier.fillMaxSize(),
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop)
                else -> Icon(
                    painterResource(R.drawable.icono_perfil), null,
                    Modifier.size(26.dp), tint = Color(0xFF216E4E)
                )
            }
        }
        Text(
            autor?.nombreUsuario ?: "Tu perfil",
            modifier = Modifier.weight(1f),
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}
