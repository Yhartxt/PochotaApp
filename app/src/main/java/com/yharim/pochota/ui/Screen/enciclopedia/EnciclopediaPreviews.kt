package com.yharim.pochota.ui.Screen.enciclopedia

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import com.yharim.pochota.ui.Screen.detalleplanta.DetallePlantaScreen
import com.yharim.pochota.ui.Screen.detalleplanta.DetallePlantaUiState
import com.yharim.pochota.ui.Screen.detalleplanta.florDeMayoFichaEjemplo
import com.yharim.pochota.ui.components.DestinoPrincipal
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.R
import com.yharim.pochota.ui.theme.PochotaTheme

// ÚNICA PLANTA DE EJEMPLO. Datos visuales tomados de la captura del usuario.
// IDs negativos ficticios: no corresponden a registros de la API ni deben enviarse.
// El ViewModel de producción NO carga este ejemplo.
private val categoriasEjemplo = listOf(
    CategoriaEnciclopediaUiState(id = -1, nombre = "Tropical"),
    CategoriaEnciclopediaUiState(id = -2, nombre = "Ornamental")
)
private val florDeMayoEjemplo = PlantaEnciclopediaUiState(
    id = -1,
    nombreComun = "Flor de mayo",
    nombreCientifico = "Plumeria rubra",
    descripcion = "La Plumeria rubra, conocida como flor de mayo o frangipani, es un árbol " +
        "pequeño de clima tropical, famoso por sus flores aromáticas de colores blancos, " +
        "amarillos, rosas o rojos.",
    categorias = categoriasEjemplo,
    imagenLocal = R.drawable.flor_mayo
)
private val estadoEjemplo = EnciclopediaUiState(
    plantas = listOf(florDeMayoEjemplo),
    categorias = categoriasEjemplo,
    totalPlantas = 1
)

@Preview(name = "Enciclopedia · flor de mayo", showBackground = true, widthDp = 402, heightDp = 874)
@Composable
fun EnciclopediaScreenPreview() {
    VistaPreviaEnciclopedia(estadoEjemplo)
}

@Preview(name = "Enciclopedia · compacta", showBackground = true, widthDp = 320, heightDp = 640)
@Composable
fun EnciclopediaCompactaPreview() {
    VistaPreviaEnciclopedia(estadoEjemplo)
}

@Preview(name = "Enciclopedia · listado sin descripción", showBackground = true, widthDp = 402, heightDp = 874)
@Composable
fun EnciclopediaSinDescripcionPreview() {
    VistaPreviaEnciclopedia(
        estadoEjemplo.copy(plantas = listOf(florDeMayoEjemplo.copy(descripcion = null)))
    )
}

@Preview(name = "Enciclopedia · vacía", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun EnciclopediaVaciaPreview() {
    VistaPreviaEnciclopedia(EnciclopediaUiState())
}

@Composable
private fun VistaPreviaEnciclopedia(inicial: EnciclopediaUiState) {
    var estado by remember { mutableStateOf(inicial) }
    var plantaSeleccionadaId by rememberSaveable { mutableStateOf<Int?>(null) }
    val estadosPantallas = rememberSaveableStateHolder()
    val cambiarFavorito: (Int) -> Unit = { id ->
        estado = estado.copy(
            plantas = estado.plantas.map {
                if (it.id == id) it.copy(esFavorita = !it.esFavorita) else it
            }
        )
    }

    // Simulación EXCLUSIVA de la vista previa para probar filtros y corazón sin red.
    // TODO(API): en producción la API filtra el catálogo y confirma los favoritos.
    // No copiar esta simulación al ViewModel ni al Repository.
    val plantasVisibles = estado.plantas.filter { planta ->
        val texto = estado.busqueda.trim()
        val coincideNombre = planta.nombreComun.contains(texto, ignoreCase = true) ||
            planta.nombreCientifico.contains(texto, ignoreCase = true)
        val coincideCategoria = estado.categoriaSeleccionadaId == null ||
            planta.categorias.any { it.id == estado.categoriaSeleccionadaId }
        coincideNombre && coincideCategoria
    }

    PochotaTheme(darkTheme = false) {
        // Recorrido interactivo SOLO de prueba. Se conserva el scroll del catálogo.
        val seleccionada = estado.plantas.firstOrNull { it.id == plantaSeleccionadaId }
        if (seleccionada != null) {
            DetallePlantaScreen(
                uiState = DetallePlantaUiState(
                    plantaId = seleccionada.id,
                    planta = florDeMayoFichaEjemplo.copy(esFavorita = seleccionada.esFavorita)
                ),
                destinoOrigen = DestinoPrincipal.ENCICLOPEDIA,
                onVolverClick = { plantaSeleccionadaId = null },
                onFavoritoClick = cambiarFavorito,
                onReintentarClick = {},
                onNotificacionesClick = {},
                onPerfilClick = {},
                onInicioClick = {},
                onBitacoraClick = {},
                onEnciclopediaClick = { plantaSeleccionadaId = null },
                onFavoritosClick = {},
                onComunidadClick = {}
            )
        } else {
            estadosPantallas.SaveableStateProvider("catalogo") {
                EnciclopediaScreen(
                    uiState = estado.copy(plantas = plantasVisibles),
                    onBusquedaChange = { estado = estado.copy(busqueda = it) },
                    onCategoriaChange = { estado = estado.copy(categoriaSeleccionadaId = it) },
                    onPlantaClick = { plantaSeleccionadaId = it },
                    onFavoritoClick = cambiarFavorito,
                    onNotificacionesClick = {},
                    onPerfilClick = {},
                    onInicioClick = {},
                    onBitacoraClick = {},
                    onFavoritosClick = {},
                    onComunidadClick = {}
                )
            }
        }
    }
}
