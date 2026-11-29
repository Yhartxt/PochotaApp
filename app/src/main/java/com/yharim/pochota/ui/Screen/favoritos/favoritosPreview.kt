package com.yharim.pochota.ui.Screen.favoritos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.ui.Screen.detalleplanta.DetallePlantaScreen
import com.yharim.pochota.ui.Screen.detalleplanta.DetallePlantaUiState
import com.yharim.pochota.ui.Screen.detalleplanta.florDeMayoFichaEjemplo
import com.yharim.pochota.ui.Screen.enciclopedia.PlantaEnciclopediaUiState
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.theme.PochotaTheme

// SOLO PREVIEW. Una Flor de mayo ficticia, con ID negativo, nunca enviada a la API.
// Se reutilizan fotografía y ficha de ejemplo del detalle; no hay datos de prueba
// dentro del ViewModel ni de la pantalla de producción.
private val tarjetaFavoritaEjemplo = florDeMayoFichaEjemplo.let { ficha ->
    PlantaEnciclopediaUiState(
        id = ficha.id,
        nombreComun = ficha.nombreComun,
        nombreCientifico = ficha.nombreCientifico,
        descripcion = ficha.descripcion,
        categorias = ficha.categorias,
        esFavorita = true,
        imagenLocal = ficha.imagenLocal
    )
}

@Preview(name = "Favoritos · flor de mayo", showBackground = true, widthDp = 402, heightDp = 874)
@Composable
fun FavoritosPreview() {
    VistaPreviaFavoritos(FavoritosUiState(plantas = listOf(tarjetaFavoritaEjemplo)))
}

@Preview(name = "Favoritos · compacta", showBackground = true, widthDp = 320, heightDp = 640)
@Composable
fun FavoritosCompactaPreview() {
    VistaPreviaFavoritos(FavoritosUiState(plantas = listOf(tarjetaFavoritaEjemplo)))
}

@Preview(name = "Favoritos · sin favoritos", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun FavoritosVaciosPreview() {
    VistaPreviaFavoritos(FavoritosUiState())
}

@Preview(name = "Favoritos · campos del contrato", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun FavoritosDatosContratoPreview() {
    VistaPreviaFavoritos(
        FavoritosUiState(
            plantas = listOf(tarjetaFavoritaEjemplo.copy(descripcion = null, categorias = emptyList()))
        )
    )
}

@Preview(name = "Favoritos · error", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun FavoritosErrorPreview() {
    VistaPreviaFavoritos(FavoritosUiState(mensajeError = "No se pudieron cargar tus favoritos."))
}

@Preview(name = "Favoritos · cargando", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun FavoritosCargandoPreview() {
    VistaPreviaFavoritos(FavoritosUiState(estaCargando = true))
}

@Composable
private fun VistaPreviaFavoritos(inicial: FavoritosUiState) {
    var estado by remember { mutableStateOf(inicial) }
    var plantaSeleccionadaId by rememberSaveable { mutableStateOf<Int?>(null) }
    val estadosPantallas = rememberSaveableStateHolder()

    PochotaTheme(darkTheme = false) {
        val seleccionada = florDeMayoFichaEjemplo.takeIf { it.id == plantaSeleccionadaId }
        if (seleccionada != null) {
            // La ficha sigue abierta al quitar el favorito. Al volver, la tarjeta
            // desaparece del listado. Todo este comportamiento es simulación de preview.
            val esFavorita = estado.plantas.any { it.id == seleccionada.id && it.esFavorita }
            DetallePlantaScreen(
                uiState = DetallePlantaUiState(
                    plantaId = seleccionada.id,
                    planta = seleccionada.copy(esFavorita = esFavorita)
                ),
                destinoOrigen = DestinoPrincipal.FAVORITOS,
                onVolverClick = { plantaSeleccionadaId = null },
                onFavoritoClick = { id ->
                    if (id == tarjetaFavoritaEjemplo.id) {
                        estado = estado.copy(
                            plantas = if (esFavorita) {
                                estado.plantas.filterNot { it.id == id }
                            } else {
                                estado.plantas + (inicial.plantas.firstOrNull { it.id == id }
                                    ?: tarjetaFavoritaEjemplo).copy(esFavorita = true)
                            }
                        )
                    }
                },
                onReintentarClick = {},
                onNotificacionesClick = {},
                onPerfilClick = {},
                onInicioClick = {},
                onBitacoraClick = {},
                onEnciclopediaClick = {},
                onFavoritosClick = { plantaSeleccionadaId = null },
                onComunidadClick = {}
            )
        } else {
            // Conservar la posición del listado al regresar del detalle.
            estadosPantallas.SaveableStateProvider("favoritos") {
                FavoritosScreen(
                    uiState = estado,
                    onPlantaClick = { plantaSeleccionadaId = it },
                    onReintentarClick = {},
                    onNotificacionesClick = {},
                    onPerfilClick = {},
                    onInicioClick = {},
                    onBitacoraClick = {},
                    onEnciclopediaClick = {},
                    onComunidadClick = {}
                )
            }
        }
    }
}
