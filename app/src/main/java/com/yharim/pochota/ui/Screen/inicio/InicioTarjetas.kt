package com.yharim.pochota.ui.Screen.inicio

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R

private val VerdeInicio = Color(0xFF216E4E)
private val FondoTarjeta = Color(0xFFFFF8F8)

@Composable
internal fun TarjetaBitacora(onClick: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            onClick = onClick,
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(containerColor = FondoTarjeta),
            border = BorderStroke(1.dp, Color(0xFFC5C1C1))
        ) {
            Box(
                modifier = Modifier.width(122.dp).heightIn(min = 48.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Bitácora", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        Card(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(
                containerColor = FondoTarjeta,
                contentColor = Color.Black
            ),
            border = BorderStroke(1.dp, Color(0xFFB5B0B0))
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Mi bitácora", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    Icon(
                        painter = painterResource(R.drawable.icono_bitacora),
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(Modifier.width(5.dp).height(28.dp).background(VerdeInicio))
                    Text(
                        text = "Escribe lo que has hecho hoy",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
internal fun TarjetaFavoritos(
    favorita: FavoritaInicioUiState?,
    onFavoritosClick: () -> Unit,
    onPlantaClick: () -> Unit
) {
    Card(
        onClick = onFavoritosClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = FondoTarjeta,
            contentColor = Color.Black
        ),
        border = BorderStroke(1.dp, Color(0xFF8E8989))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Favoritos", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Icon(
                    painter = painterResource(R.drawable.icono_favoritos),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }
            Text(
                text = "Las mejores plantas para ti",
                color = Color(0xFF517C65),
                fontSize = 14.sp
            )
            Spacer(Modifier.height(16.dp))
            if (favorita != null) {
                TarjetaPlanta(
                    planta = favorita,
                    onClick = onPlantaClick,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            } else {
                Text(
                    text = "Tus plantas favoritas aparecerán aquí.",
                    modifier = Modifier.padding(vertical = 16.dp),
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun TarjetaPlanta(
    planta: FavoritaInicioUiState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFCFCFC),
            contentColor = Color.Black
        ),
        border = BorderStroke(1.dp, Color(0xFF999999))
    ) {
        Image(
            painter = painterResource(planta.imagenRes),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(90.dp),
            contentScale = ContentScale.Crop
        )
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = planta.nombreComun,
                fontSize = 22.sp,
                lineHeight = 25.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = planta.nombreCientifico,
                fontSize = 14.sp,
                color = Color(0xFF517C65)
            )
            Spacer(Modifier.height(8.dp))
            Text(text = planta.descripcion, fontSize = 12.sp, lineHeight = 16.sp)
            if (planta.categoria.isNotBlank()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = planta.categoria,
                    color = Color.White,
                    fontSize = 11.sp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(VerdeInicio)
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                )
            }
        }
    }
}

@Composable
internal fun TarjetaEnciclopedia(onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = VerdeInicio,
            contentColor = Color.White
        )
    ) {
        Box(modifier = Modifier.fillMaxWidth().heightIn(min = 242.dp)) {
            Canvas(modifier = Modifier.matchParentSize()) {
                val trazo = Stroke(width = 16.dp.toPx())
                drawCircle(
                    color = Color(0xFFD9D9D9),
                    radius = 60.dp.toPx(),
                    center = Offset(size.width * 0.75f, 0f),
                    style = trazo
                )
                drawCircle(
                    color = Color(0xFFD9D9D9),
                    radius = 60.dp.toPx(),
                    center = Offset(72.dp.toPx(), size.height),
                    style = trazo
                )
            }
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                Text("Enciclopedia", fontSize = 28.sp, lineHeight = 34.sp)
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Mira todas las plantas interesantes que hay en nuestra enciclopedia " +
                        "e investiga más sobre las plantas que más te gusten.",
                    fontSize = 16.sp,
                    lineHeight = 20.sp
                )
                Spacer(Modifier.height(24.dp))
                Box(
                    modifier = Modifier
                        .align(Alignment.End)
                        .width(156.dp)
                        .heightIn(min = 40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFD9EAD7)),
                    contentAlignment = Alignment.Center
                ) {
                    // Toda la tarjeta es un único botón, incluida esta llamada a la acción.
                    Text("¡Investiga aquí!", color = Color.Black, fontSize = 15.sp)
                }
            }
        }
    }
}
