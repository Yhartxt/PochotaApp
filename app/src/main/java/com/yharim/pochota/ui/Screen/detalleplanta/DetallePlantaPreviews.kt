package com.yharim.pochota.ui.Screen.detalleplanta

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.R
import com.yharim.pochota.ui.Screen.enciclopedia.CategoriaEnciclopediaUiState
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.theme.PochotaTheme

// SOLO PREVIEW: no es una ficha validada ni un registro de la API.
// ID ficticio negativo. Descripción abreviada de la referencia del usuario.
// Recomendaciones usa texto demostrativo para no inventar cuidados botánicos.
internal val florDeMayoFichaEjemplo = FichaPlantaUiState(
    id = -1,
    nombreComun = "Flor de mayo",
    nombreCientifico = "Plumeria rubra",
    descripcion = "Árbol tropical de flores aromáticas en tonos blancos, amarillos, " +
        "rosados y rojizos, apreciado como planta ornamental.",
    habitat = "Regiones tropicales.",
    recomendaciones = "Aquí se mostrarán las recomendaciones de cuidado registradas para esta planta.",
    categorias = listOf(
        CategoriaEnciclopediaUiState(-1, "Tropical"),
        CategoriaEnciclopediaUiState(-2, "Ornamental")
    ),
    imagenLocal = R.drawable.flor_mayo
)

@Preview(name = "Detalle · Enciclopedia", showBackground = true, widthDp = 402, heightDp = 874)
@Composable
fun DetallePlantaPreview() {
    VistaPreviaDetalle(
        DetallePlantaUiState(plantaId = -1, planta = florDeMayoFichaEjemplo)
    )
}

@Preview(name = "Detalle · desde Favoritos", showBackground = true, widthDp = 320, heightDp = 640)
@Composable
fun DetalleDesdeFavoritosPreview() {
    VistaPreviaDetalle(
        DetallePlantaUiState(plantaId = -1, planta = florDeMayoFichaEjemplo.copy(esFavorita = true)),
        origen = DestinoPrincipal.FAVORITOS
    )
}

@Preview(name = "Detalle · texto grande", showBackground = true, widthDp = 320, heightDp = 640, fontScale = 1.5f)
@Composable
fun DetalleTextoGrandePreview() {
    VistaPreviaDetalle(
        DetallePlantaUiState(plantaId = -1, planta = florDeMayoFichaEjemplo)
    )
}

@Preview(name = "Detalle · error", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun DetalleErrorPreview() {
    VistaPreviaDetalle(
        DetallePlantaUiState(plantaId = 1, mensajeError = "No se pudo cargar la planta.")
    )
}

@Preview(name = "Detalle · cargando", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun DetalleCargandoPreview() {
    VistaPreviaDetalle(DetallePlantaUiState(plantaId = 1, estaCargando = true))
}

@Preview(name = "Detalle · sin datos opcionales", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun DetalleSinDatosPreview() {
    VistaPreviaDetalle(
        DetallePlantaUiState(
            plantaId = -1,
            planta = florDeMayoFichaEjemplo.copy(
                descripcion = null, habitat = null, recomendaciones = null,
                categorias = emptyList(), imagenLocal = null
            )
        )
    )
}

@Composable
private fun VistaPreviaDetalle(
    inicial: DetallePlantaUiState,
    origen: DestinoPrincipal = DestinoPrincipal.ENCICLOPEDIA
) {
    var estado by remember { mutableStateOf(inicial) }
    PochotaTheme(darkTheme = false) {
        DetallePlantaScreen(
            uiState = estado,
            destinoOrigen = origen,
            onVolverClick = {},
            // Simulación visual, nunca se guarda ni se envía a un Repository.
            onFavoritoClick = {
                estado = estado.copy(planta = estado.planta?.let { it.copy(esFavorita = !it.esFavorita) })
            },
            onReintentarClick = {},
            onNotificacionesClick = {},
            onPerfilClick = {},
            onInicioClick = {},
            onBitacoraClick = {},
            onEnciclopediaClick = {},
            onFavoritosClick = {},
            onComunidadClick = {}
        )
    }
}
