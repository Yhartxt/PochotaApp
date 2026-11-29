package com.yharim.pochota.ui.Screen.detalleplanta

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.components.PochotaScaffold

/**
 * Ficha compartida. destinoOrigen conserva marcada Enciclopedia o Favoritos.
 * El contenedor gestiona volver y el gesto Atrás; esta vista solo comunica eventos.
 */
@Composable
fun DetallePlantaScreen(
    uiState: DetallePlantaUiState,
    destinoOrigen: DestinoPrincipal,
    onVolverClick: () -> Unit,
    onFavoritoClick: (Int) -> Unit,
    onReintentarClick: () -> Unit,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit,
    onComunidadClick: () -> Unit
) {
    PochotaScaffold(
        destinoActual = destinoOrigen,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = onBitacoraClick,
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick,
        onComunidadClick = onComunidadClick
    ) { innerPadding ->
        // La ficha puede ser larga: todo el texto se desplaza, las barras permanecen.
        // Al abrir otro ID se comienza arriba, sin conservar el scroll de otra ficha.
        key(uiState.plantaId) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
                    .background(Color(0xFFF4F5F3))
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextButton(onClick = onVolverClick) {
                    Text("Volver", color = Color(0xFF216E4E))
                }
                when {
                    uiState.estaCargando -> {
                        Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = Color(0xFF216E4E))
                        }
                        Text("Cargando planta…")
                    }
                    uiState.mensajeError != null -> {
                        Text(uiState.mensajeError, color = Color(0xFFB3261E))
                        if (uiState.plantaId != null) {
                            TextButton(onClick = onReintentarClick) {
                                Text("Reintentar", color = Color(0xFF216E4E))
                            }
                        }
                    }
                    uiState.planta != null -> FichaPlanta(
                        planta = uiState.planta,
                        actualizandoFavorito = uiState.actualizandoFavorito,
                        errorFavorito = uiState.errorFavorito,
                        onFavoritoClick = onFavoritoClick
                    )
                    else -> Text(
                        "No hay información de esta planta para mostrar.",
                        modifier = Modifier.padding(vertical = 24.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun FichaPlanta(
    planta: FichaPlantaUiState,
    actualizandoFavorito: Boolean,
    errorFavorito: String?,
    onFavoritoClick: (Int) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = Color(0xFFFAFAF8),
        contentColor = Color(0xFF161616),
        border = BorderStroke(1.dp, Color(0xFFCDCFCA)),
        shadowElevation = 6.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ImagenDetalle(planta)
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        planta.nombreComun,
                        modifier = Modifier.weight(1f),
                        fontSize = 26.sp,
                        lineHeight = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                    IconToggleButton(
                        checked = planta.esFavorita,
                        enabled = !actualizandoFavorito,
                        onCheckedChange = { onFavoritoClick(planta.id) }
                    ) {
                        if (actualizandoFavorito) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = Color(0xFF216E4E),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(
                                painter = painterResource(R.drawable.icono_favoritos),
                                contentDescription = if (planta.esFavorita) {
                                    "Quitar ${planta.nombreComun} de favoritos"
                                } else {
                                    "Agregar ${planta.nombreComun} a favoritos"
                                },
                                tint = if (planta.esFavorita) Color(0xFF216E4E) else Color(0xFF222222),
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                }
                Text(
                    "Nombre científico: ${planta.nombreCientifico}",
                    fontStyle = FontStyle.Italic,
                    color = Color(0xFF517C65),
                    fontSize = 16.sp,
                    lineHeight = 22.sp
                )
                errorFavorito?.let { Text(it, color = Color(0xFFB3261E)) }
            }
            ApartadoPlanta("Descripción", planta.descripcion)
            ApartadoPlanta("Hábitat", planta.habitat)
            ApartadoPlanta("Recomendaciones", planta.recomendaciones)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Categorías", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                if (planta.categorias.isEmpty()) {
                    Text("Sin categorías asignadas.", color = Color(0xFF555555))
                } else {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        planta.categorias.forEach { categoria ->
                            Surface(
                                color = Color(0xFF216E4E),
                                contentColor = Color.White,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    categoria.nombre,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ApartadoPlanta(titulo: String, contenido: String?) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(titulo, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFD3D6D0))
        ) {
            // No se inventa información ni se trunca el texto recibido de la API.
            Text(
                text = contenido?.takeIf { it.isNotBlank() } ?: "Información no disponible.",
                color = Color(0xFF216E4E),
                fontSize = 16.sp,
                lineHeight = 23.sp,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}

@Composable
private fun ImagenDetalle(planta: FichaPlantaUiState) {
    Box(
        modifier = Modifier.fillMaxWidth().aspectRatio(1.5f)
            .clip(RoundedCornerShape(16.dp)).background(Color(0xFFE8EDE9)),
        contentAlignment = Alignment.Center
    ) {
        val imagen = planta.imagenDecodificada
        val recurso = planta.imagenLocal
        when {
            imagen != null -> Image(
                bitmap = imagen,
                contentDescription = planta.nombreComun,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            recurso != null -> Image(
                painter = painterResource(recurso),
                contentDescription = planta.nombreComun,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            else -> Icon(
                painter = painterResource(R.drawable.icono_imagen),
                contentDescription = "Imagen no disponible",
                modifier = Modifier.size(40.dp),
                tint = Color(0xFF517C65)
            )
        }
    }
}
