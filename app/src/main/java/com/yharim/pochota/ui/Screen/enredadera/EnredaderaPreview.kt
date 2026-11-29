package com.yharim.pochota.ui.Screen.enredadera

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import com.yharim.pochota.ui.Screen.publicacion.VistaPreviaCrearPublicacion
import com.yharim.pochota.ui.Screen.publicaciones.VistaPreviaDetallePublicacion
import com.yharim.pochota.ui.Screen.publicaciones.detallePublicacionEjemplo
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.R
import com.yharim.pochota.ui.theme.PochotaTheme
import com.yharim.pochota.ui.Screen.notifiaciones.VistaPreviaNotificaciones
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.Screen.perfil.VistaPreviaPerfil

// SOLO PREVIEW: publicación ficticia basada en la captura, con IDs negativos.
// Nunca se inserta en el ViewModel ni se envía a la API. La fecha es del ejemplo,
// no se calcula a partir del reloj del teléfono.
internal val publicacionEnredaderaEjemplo = PublicacionUiState(
    id = -1,
    autor = AutorPublicacionUiState(id = -1, nombreUsuario = "Dave_El_loco96"),
    fechaPublicacionTexto = "22 de noviembre de 2026",
    titulo = "¿Alguien conoce esta planta?",
    contenido = "Hace unos días vi una planta por la calle y quería saber su nombre. ¿Alguien lo sabe?"
)

@Preview(name = "Enredadera · muro", showBackground = true, widthDp = 402, heightDp = 874)
@Composable
fun EnredaderaPreview() {
    VistaPreviaEnredadera(
        EnredaderaUiState(publicaciones = listOf(publicacionEnredaderaEjemplo), totalPublicaciones = 1)
    )
}

@Preview(name = "Enredadera · compacta", showBackground = true, widthDp = 320, heightDp = 640)
@Composable
fun EnredaderaCompactaPreview() {
    VistaPreviaEnredadera(
        EnredaderaUiState(publicaciones = listOf(publicacionEnredaderaEjemplo), totalPublicaciones = 1)
    )
}

@Preview(name = "Enredadera · foto y sin título", showBackground = true, widthDp = 320, heightDp = 640, fontScale = 1.3f)
@Composable
fun EnredaderaConFotoPreview() {
    VistaPreviaEnredadera(
        EnredaderaUiState(
            publicaciones = listOf(
                publicacionEnredaderaEjemplo.copy(titulo = null, imagenLocal = R.drawable.flor_mayo)
            ),
            totalPublicaciones = 1
        )
    )
}

@Preview(name = "Enredadera · vacía", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun EnredaderaVaciaPreview() {
    VistaPreviaEnredadera(EnredaderaUiState())
}

@Preview(name = "Enredadera · cargando", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun EnredaderaCargandoPreview() {
    VistaPreviaEnredadera(EnredaderaUiState(estaCargando = true))
}

@Preview(name = "Enredadera · error", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun EnredaderaErrorPreview() {
    VistaPreviaEnredadera(EnredaderaUiState(mensajeError = "No se pudieron cargar las publicaciones."))
}

@Composable
private fun VistaPreviaEnredadera(estado: EnredaderaUiState) {
    var creandoPublicacion by rememberSaveable { mutableStateOf(false) }
    var mostrandoNotificaciones by rememberSaveable { mutableStateOf(false) }
    var mostrandoPerfil by rememberSaveable { mutableStateOf(false) }
    var publicacionSeleccionadaId by rememberSaveable { mutableStateOf<Int?>(null) }
    val pantallas = rememberSaveableStateHolder()
    val seleccionada = estado.publicaciones.firstOrNull { it.id == publicacionSeleccionadaId }
    if (mostrandoPerfil) {
        VistaPreviaPerfil(onVolverClick = { mostrandoPerfil = false })
    } else if (mostrandoNotificaciones) {
        VistaPreviaNotificaciones(
            destinoOrigen = DestinoPrincipal.COMUNIDAD,
            onVolverClick = { mostrandoNotificaciones = false }
        )
    } else if (creandoPublicacion) {
        VistaPreviaCrearPublicacion(onVolverClick = { creandoPublicacion = false })
    } else if (seleccionada != null) {
        VistaPreviaDetallePublicacion(
            inicial = detallePublicacionEjemplo.copy(publicacion = seleccionada),
            onVolverClick = { publicacionSeleccionadaId = null }
        )
    } else {
        pantallas.SaveableStateProvider("muro") {
            PochotaTheme(darkTheme = false) {
                EnredaderaScreen(
                    uiState = estado,
                    onPublicacionClick = { publicacionSeleccionadaId = it },
                    onCrearPublicacionClick = { creandoPublicacion = true },
                    onReintentarClick = {},
                    onCargarMasClick = {},
                    onNotificacionesClick = { mostrandoNotificaciones = true },
                    onPerfilClick = { mostrandoPerfil = true },
                    onInicioClick = {},
                    onBitacoraClick = {},
                    onEnciclopediaClick = {},
                    onFavoritosClick = {}
                )
            }
        }
    }
}
