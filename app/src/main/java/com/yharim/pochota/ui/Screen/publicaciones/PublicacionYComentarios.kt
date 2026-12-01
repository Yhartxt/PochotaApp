package com.yharim.pochota.ui.Screen.publicaciones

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.yharim.pochota.R
import com.yharim.pochota.ui.Screen.enredadera.AutorPublicacionUiState
import com.yharim.pochota.ui.Screen.enredadera.PublicacionUiState

@Composable
internal fun PublicacionCompleta(publicacion: PublicacionUiState) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFFFF8F8),
        contentColor = Color(0xFF171717),
        border = BorderStroke(1.dp, Color(0xFF999999))
    ) {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AvatarComentario(publicacion.autor)
                Column(Modifier.weight(1f)) {
                    Text(publicacion.autor.nombreUsuario, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(publicacion.fechaPublicacionTexto, fontSize = 12.sp, color = Color(0xFF555555))
                }
            }
            publicacion.titulo?.takeIf { it.isNotBlank() }?.let {
                Text(it, color = Color(0xFF216E4E), fontSize = 22.sp,
                    lineHeight = 27.sp, fontWeight = FontWeight.Bold)
            }
            // A diferencia de la tarjeta del muro, aquí no se recorta el texto.
            Text(publicacion.contenido, fontSize = 17.sp, lineHeight = 23.sp,
                fontWeight = FontWeight.SemiBold)
            val imagen = publicacion.imagenDecodificada
            val recurso = publicacion.imagenLocal
            val url = publicacion.imagenUrl
            val modificador = Modifier.widthIn(max = 260.dp).fillMaxWidth()
                .aspectRatio(1.5f).clip(RoundedCornerShape(12.dp))
            if (url != null) {
                AsyncImage(
                    model = url,
                    contentDescription = "Fotografía de la publicación",
                    modifier = modificador,
                    contentScale = ContentScale.Fit
                )
            } else if (imagen != null) {
                Image(imagen, "Fotografía de la publicación", modificador, contentScale = ContentScale.Fit)
            } else if (recurso != null) {
                Image(painterResource(recurso), "Fotografía de la publicación",
                    modificador, contentScale = ContentScale.Fit)
            }
        }
    }
}

@Composable
internal fun ComentarioBurbuja(comentario: ComentarioUiState) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = FormaComentario,
        color = Color(0xFFFFF8F8),
        contentColor = Color(0xFF171717),
        border = BorderStroke(1.dp, Color(0xFFAAAAAA))
    ) {
        Row(
            modifier = Modifier.padding(start = 28.dp, end = 12.dp, top = 10.dp, bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AvatarComentario(comentario.autor)
            Column(
                Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(comentario.autor.nombreUsuario, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(comentario.fechaComentarioTexto, fontSize = 11.sp,
                    lineHeight = 15.sp, color = Color(0xFF555555))
                Text(comentario.texto, fontSize = 14.sp, lineHeight = 19.sp)
            }
        }
    }
}

/** Punta de la burbuja; la altura la determina el texto, nunca se fija. */
private object FormaComentario : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val punta = with(density) { 22.dp.toPx() }.coerceAtMost(size.width / 4)
        val path = Path().apply {
            moveTo(0f, 0f)
            lineTo(size.width, 0f)
            lineTo(size.width, size.height)
            lineTo(punta, size.height)
            lineTo(punta, punta.coerceAtMost(size.height))
            close()
        }
        return Outline.Generic(path)
    }
}

@Composable
private fun AvatarComentario(autor: AutorPublicacionUiState) {
    Box(
        Modifier.size(34.dp).clip(CircleShape).background(Color(0xFFD9E8D6)),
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
            foto != null -> Image(foto, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
            recurso != null -> Image(painterResource(recurso), null, Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop)
            else -> Icon(painterResource(R.drawable.icono_perfil), null,
                Modifier.size(24.dp), tint = Color(0xFF216E4E))
        }
    }
}
