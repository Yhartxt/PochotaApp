package com.yharim.pochota.ui.Screen.publicaciones

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.R
import com.yharim.pochota.ui.Screen.enredadera.AutorPublicacionUiState
import com.yharim.pochota.ui.Screen.enredadera.publicacionEnredaderaEjemplo
import com.yharim.pochota.ui.theme.PochotaTheme

// SOLO PREVIEW: datos ficticios y fotografía local, nunca enviados a la API.
internal val detallePublicacionEjemplo = DetallePublicacionUiState(
    publicacion = publicacionEnredaderaEjemplo.copy(imagenLocal = R.drawable.flor_mayo),
    comentarios = listOf(
        ComentarioUiState(
            id = -1, publicacionId = -1,
            autor = AutorPublicacionUiState(-2, "Dr.Zomboss"),
            texto = "Me recuerda a las flores de mayo del jardín.",
            fechaComentarioTexto = "22 de noviembre de 2026"
        ),
        ComentarioUiState(
            id = -2, publicacionId = -1,
            autor = AutorPublicacionUiState(-3, "Come_esmeraldas67"),
            texto = "¡Qué bonito color! Gracias por compartir la fotografía.",
            fechaComentarioTexto = "22 de noviembre de 2026"
        ),
        ComentarioUiState(
            id = -3, publicacionId = -1,
            autor = AutorPublicacionUiState(-4, "XxMasterFlowersCj18Xx"),
            texto = "Está bonita.",
            fechaComentarioTexto = "22 de noviembre de 2026"
        )
    )
)

@Preview(name = "Publicación y comentarios", showBackground = true, widthDp = 402, heightDp = 874)
@Composable
fun PublicacionesPreview() {
    VistaPreviaDetallePublicacion()
}

@Preview(name = "Comentarios · compacta y letra grande", showBackground = true, widthDp = 320, heightDp = 640, fontScale = 1.3f)
@Composable
fun ComentariosCompactaPreview() {
    VistaPreviaDetallePublicacion(detallePublicacionEjemplo.copy(comentario = "¡Qué bonitas flores!"))
}

@Preview(name = "Comentarios · sin comentarios", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun ComentariosVaciosPreview() {
    VistaPreviaDetallePublicacion(detallePublicacionEjemplo.copy(comentarios = emptyList()))
}

@Preview(name = "Comentarios · error de envío", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun ComentarioErrorPreview() {
    VistaPreviaDetallePublicacion(detallePublicacionEjemplo.copy(
        comentario = "¡Qué bonitas flores!",
        errorEnvio = "No se pudo enviar el comentario. Inténtalo de nuevo."
    ))
}

@Preview(name = "Comentarios · límite de texto", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun ComentarioLimitePreview() {
    VistaPreviaDetallePublicacion(detallePublicacionEjemplo.copy(comentario = "a".repeat(501)))
}

@Composable
internal fun VistaPreviaDetallePublicacion(
    inicial: DetallePublicacionUiState = detallePublicacionEjemplo,
    onVolverClick: () -> Unit = {}
) {
    var estado by remember(inicial.publicacion?.id) { mutableStateOf(inicial) }
    PochotaTheme(darkTheme = false) {
        DetallePublicacionScreen(
            uiState = estado,
            onComentarioChange = { estado = estado.copy(comentario = it, errorComentario = null, errorEnvio = null) },
            onEnviarComentarioClick = {
                // SIMULACIÓN EXCLUSIVA DEL PREVIEW: no confirma un POST real.
                val publicacion = estado.publicacion
                if (publicacion != null && estado.puedeEnviarComentario) {
                    val idEjemplo = (estado.comentarios.minOfOrNull { it.id } ?: 0) - 1
                    estado = estado.copy(
                        comentario = "",
                        comentarios = estado.comentarios + ComentarioUiState(
                            id = idEjemplo,
                            publicacionId = publicacion.id,
                            autor = AutorPublicacionUiState(-5, "Caza_Covenat96"),
                            texto = estado.comentario,
                            fechaComentarioTexto = "22 de noviembre de 2026"
                        )
                    )
                }
            },
            onReintentarComentariosClick = {},
            onVolverClick = onVolverClick,
            onNotificacionesClick = {},
            onPerfilClick = {},
            onInicioClick = {},
            onBitacoraClick = {},
            onEnciclopediaClick = {},
            onFavoritosClick = {}
        )
    }
}
