package com.yharim.pochota.ui.Screen.enciclopedia

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R

@Composable
fun PlantaEnciclopediaCard(
    planta: PlantaEnciclopediaUiState,
    onPlantaClick: (Int) -> Unit,
    onFavoritoClick: ((Int) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onPlantaClick(planta.id) },
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFCFCFC),
            contentColor = Color.Black
        ),
        border = BorderStroke(1.dp, Color(0xFF999999))
    ) {
        ImagenPlanta(planta)
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = planta.nombreComun,
                        fontSize = 22.sp,
                        lineHeight = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = planta.nombreCientifico,
                        color = Color(0xFF517C65),
                        fontStyle = FontStyle.Italic,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                }
                // En Favoritos se omite esta acción: el corazón está en el detalle.
                // En Enciclopedia sigue siendo independiente del clic en la tarjeta.
                // TODO(API): el contenedor enviará el ID para guardar/quitar.
                onFavoritoClick?.let { cambiarFavorito ->
                    IconToggleButton(
                        checked = planta.esFavorita,
                        onCheckedChange = { cambiarFavorito(planta.id) }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.icono_favoritos),
                            contentDescription = if (planta.esFavorita) {
                                "Quitar ${planta.nombreComun} de favoritos"
                            } else {
                                "Agregar ${planta.nombreComun} a favoritos"
                            },
                            modifier = Modifier.size(28.dp),
                            tint = if (planta.esFavorita) Color(0xFF216E4E) else Color(0xFF222222)
                        )
                    }
                }
            }

            // El listado del contrato no incluye descripción. Mostrarla solo si existe.
            planta.descripcion?.takeIf { it.isNotBlank() }?.let { descripcion ->
                Spacer(Modifier.height(8.dp))
                Text(text = descripcion, fontSize = 14.sp, lineHeight = 19.sp)
            }

            if (planta.categorias.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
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
                                text = categoria.nombre,
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ImagenPlanta(planta: PlantaEnciclopediaUiState) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(114.dp)
            .background(Color(0xFFE8EDE9)),
        contentAlignment = Alignment.Center
    ) {
        val imagen = planta.imagenDecodificada
        val recurso = planta.imagenLocal
        when {
            imagen != null -> Image(
                bitmap = imagen,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            recurso != null -> Image(
                painter = painterResource(recurso),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            else -> Icon(
                painter = painterResource(R.drawable.icono_imagen),
                contentDescription = "Imagen no disponible",
                modifier = Modifier.size(32.dp),
                tint = Color(0xFF517C65)
            )
        }
    }
}

/** Vista aislada de la variante compartida sin corazón, con datos ficticios. */
@androidx.compose.ui.tooling.preview.Preview(showBackground = true, widthDp = 360)
@Composable
private fun PlantaFavoritaCardPreview() {
    com.yharim.pochota.ui.theme.PochotaTheme(darkTheme = false) {
        PlantaEnciclopediaCard(
            planta = PlantaEnciclopediaUiState(
                id = -1,
                nombreComun = "Flor de mayo",
                nombreCientifico = "Plumeria rubra",
                esFavorita = true,
                imagenLocal = R.drawable.flor_mayo
            ),
            onPlantaClick = {}
        )
    }
}
