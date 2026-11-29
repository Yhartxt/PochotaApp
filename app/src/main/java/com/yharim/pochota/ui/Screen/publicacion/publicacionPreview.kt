package com.yharim.pochota.ui.Screen.publicacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.R
import com.yharim.pochota.ui.Screen.enredadera.AutorPublicacionUiState
import com.yharim.pochota.ui.theme.PochotaTheme

// SOLO PREVIEW: identidad ficticia de la referencia. En producción viene de la sesión.
private val borradorEjemplo = CrearPublicacionUiState(
    autor = AutorPublicacionUiState(id = -1, nombreUsuario = "Caza_Covenat96")
)

@Preview(name = "Crear publicación", showBackground = true, widthDp = 402, heightDp = 874)
@Composable
fun CrearPublicacionPreview() {
    VistaPreviaCrearPublicacion()
}

@Preview(name = "Crear publicación · imagen y letra grande", showBackground = true, widthDp = 320, heightDp = 640, fontScale = 1.3f)
@Composable
fun CrearPublicacionConImagenPreview() {
    VistaPreviaCrearPublicacion(
        borradorEjemplo.copy(
            contenido = "Encontré esta planta y me gustaría saber su nombre.",
            imagenLocal = R.drawable.flor_mayo
        )
    )
}

@Preview(name = "Crear publicación · error sin perder borrador", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun CrearPublicacionErrorPreview() {
    VistaPreviaCrearPublicacion(
        borradorEjemplo.copy(
            contenido = "¿Alguien conoce esta planta?",
            mensajeError = "No se pudo publicar. Inténtalo de nuevo."
        )
    )
}

@Preview(name = "Crear publicación · enviando", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun CrearPublicacionEnviandoPreview() {
    VistaPreviaCrearPublicacion(
        borradorEjemplo.copy(contenido = "¿Alguien conoce esta planta?", estaPublicando = true)
    )
}

@Composable
internal fun VistaPreviaCrearPublicacion(
    inicial: CrearPublicacionUiState = borradorEjemplo,
    onVolverClick: () -> Unit = {}
) {
    var estado by remember { mutableStateOf(inicial) }
    PochotaTheme(darkTheme = false) {
        CrearPublicacionScreen(
            uiState = estado,
            onContenidoChange = { estado = estado.copy(contenido = it, errorContenido = null) },
            // El preview sustituye la galería por una imagen de demostración.
            // CrearPublicacionRoute usa el Photo Picker real en un dispositivo.
            onAgregarImagenClick = { estado = estado.copy(imagenLocal = R.drawable.flor_mayo) },
            onQuitarImagenClick = { estado = estado.copy(imagenLocal = null) },
            // Sin simulación de éxito: no se guarda ni se inserta nada en el muro.
            onPublicarClick = {},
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
