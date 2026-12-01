package com.yharim.pochota.ui.Screen.enredadera

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.yharim.pochota.R

/** La tarjeta completa abre la publicación. No realiza navegación ni peticiones. */
@Composable
fun PublicacionCard(
    publicacion: PublicacionUiState,
    onPublicacionClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onPublicacionClick(publicacion.id) },
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF8F8),
            contentColor = Color(0xFF171717)
        ),
        border = BorderStroke(1.dp, Color(0xFF999999))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AvatarAutor(publicacion.autor)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        publicacion.autor.nombreUsuario,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (publicacion.fechaPublicacionTexto.isNotBlank()) {
                        Text(
                            publicacion.fechaPublicacionTexto,
                            fontSize = 12.sp,
                            lineHeight = 17.sp,
                            color = Color(0xFF555555)
                        )
                    }
                }
            }
            publicacion.titulo?.takeIf { it.isNotBlank() }?.let { titulo ->
                Text(
                    titulo,
                    color = Color(0xFF216E4E),
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    lineHeight = 26.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (publicacion.contenido.isNotBlank()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFFFF8F8),
                    border = BorderStroke(1.dp, Color(0xFF999999))
                ) {
                    // Extracto para el muro. La próxima vista mostrará el contenido completo.
                    Text(
                        publicacion.contenido,
                        modifier = Modifier.padding(12.dp),
                        fontSize = 15.sp,
                        lineHeight = 21.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 5,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            val imagen = publicacion.imagenDecodificada
            val recurso = publicacion.imagenLocal
            if (imagen != null || recurso != null) {
                val modificadorImagen = Modifier.fillMaxWidth()
                    .aspectRatio(1.5f).clip(RoundedCornerShape(10.dp))
                if (imagen != null) {
                    Image(
                        bitmap = imagen,
                        contentDescription = "Fotografía de la publicación",
                        modifier = modificadorImagen,
                        contentScale = ContentScale.Crop
                    )
                } else if (recurso != null) {
                    Image(
                        painter = painterResource(recurso),
                        contentDescription = "Fotografía de la publicación",
                        modifier = modificadorImagen,
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

@Composable
private fun AvatarAutor(autor: AutorPublicacionUiState) {
    Box(
        modifier = Modifier.size(36.dp).clip(CircleShape).background(Color(0xFFD9E8D6)),
        contentAlignment = Alignment.Center
    ) {
        val foto = autor.fotoDecodificada
        val recurso = autor.fotoLocal
        val url = autor.fotoUrl
        when {
            url != null -> AsyncImage(
                model = url,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            foto != null -> Image(
                bitmap = foto,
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
                painter = painterResource(R.drawable.icono_perfil),
                contentDescription = null,
                tint = Color(0xFF216E4E),
                modifier = Modifier.size(26.dp)
            )
        }
    }
}
