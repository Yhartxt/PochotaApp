package com.yharim.pochota.ui.Screen.notifiaciones

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.theme.PochotaTheme

// SOLO PREVIEW: IDs negativos y fechas relativas fijas, tomados del diseño.
// No representan usuarios, comentarios ni publicaciones reales.
private val avisosEjemplo = listOf(
    Triple("Tilin_insano", "Riégala más seguido", "Hace 5 min"),
    Triple("verde_luna", "¡Ya se ve mucho mejor!", "Hace 24 min"),
    Triple("jardin_de_ana", "Prueba con un poco más de luz.", "Hace 1 h"),
    Triple("plantitas_23", "Qué bonita está tu planta.", "Hace 3 h"),
    Triple("hojas_verdes", "A la mía también le pasó.", "Ayer")
).mapIndexed { indice, (autor, texto, fecha) ->
    NotificacionUiState(
        id = -(indice + 1),
        comentarioId = -(indice + 11),
        publicacionId = -1,
        autorComentario = autor,
        mensaje = "$autor comentó tu publicación: '$texto'",
        fechaTexto = fecha,
        textoComentario = texto
    )
}

@Preview(name = "Notificaciones", showBackground = true, widthDp = 402, heightDp = 940)
@Composable
fun NotificacionesPreview() {
    VistaPreviaNotificaciones()
}

@Preview(name = "Notificaciones · compacta y letra grande", showBackground = true, widthDp = 320, heightDp = 640, fontScale = 1.3f)
@Composable
fun NotificacionesCompactaPreview() {
    VistaPreviaNotificaciones()
}

@Preview(name = "Notificaciones · respuesta del contrato", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun NotificacionesContratoPreview() {
    VistaPreviaNotificaciones(
        NotificacionesUiState(notificaciones = listOf(avisosEjemplo.first().copy(textoComentario = null)))
    )
}

@Preview(name = "Notificaciones · vacía", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun NotificacionesVaciasPreview() {
    VistaPreviaNotificaciones(NotificacionesUiState())
}

@Preview(name = "Notificaciones · cargando", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun NotificacionesCargandoPreview() {
    VistaPreviaNotificaciones(NotificacionesUiState(estaCargando = true))
}

@Preview(name = "Notificaciones · error", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun NotificacionesErrorPreview() {
    VistaPreviaNotificaciones(NotificacionesUiState(mensajeError = "No se pudieron cargar tus notificaciones."))
}

@Composable
internal fun VistaPreviaNotificaciones(
    estado: NotificacionesUiState = NotificacionesUiState(notificaciones = avisosEjemplo),
    destinoOrigen: DestinoPrincipal = DestinoPrincipal.INICIO,
    onVolverClick: () -> Unit = {}
) {
    PochotaTheme(darkTheme = false) {
        NotificacionesScreen(
            uiState = estado,
            destinoOrigen = destinoOrigen,
            onVolverClick = onVolverClick,
            onReintentarClick = {},
            onPerfilClick = {},
            onInicioClick = { if (destinoOrigen == DestinoPrincipal.INICIO) onVolverClick() },
            onBitacoraClick = {},
            onEnciclopediaClick = {},
            onFavoritosClick = {},
            onComunidadClick = { if (destinoOrigen == DestinoPrincipal.COMUNIDAD) onVolverClick() }
        )
    }
}
