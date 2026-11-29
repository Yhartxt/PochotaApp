package com.yharim.pochota.ui.Screen.inicio

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.R
import com.yharim.pochota.ui.theme.PochotaTheme

// Ejemplo tomado de la captura del diseño. No es una respuesta de la API ni un favorito real.
private val estadoDiseno = InicioUiState(
    favoritaDestacada = FavoritaInicioUiState(
        nombreComun = "Flor de mayo",
        nombreCientifico = "Plumeria rubra",
        descripcion = "La Plumeria rubra, conocida como flor de mayo o frangipani, es un árbol " +
            "pequeño de clima tropical, famoso por sus flores aromáticas de colores blancos, " +
            "amarillos, rosas o rojos.",
        categoria = "Tropical",
        imagenRes = R.drawable.flor_mayo
    )
)

@Preview(name = "Inicio · diseño", showBackground = true, widthDp = 402, heightDp = 930)
@Composable
fun InicioScreenPreview() {
    VistaPreviaInicio(estadoDiseno)
}

@Preview(name = "Inicio · teléfono pequeño", showBackground = true, widthDp = 320, heightDp = 640)
@Composable
fun InicioCompactoPreview() {
    VistaPreviaInicio(estadoDiseno)
}

@Preview(name = "Inicio · sin favoritos", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun InicioSinFavoritosPreview() {
    VistaPreviaInicio(InicioUiState())
}

@Composable
private fun VistaPreviaInicio(estado: InicioUiState) {
    PochotaTheme(darkTheme = false) {
        InicioScreen(
            uiState = estado,
            onNotificacionesClick = {},
            onPerfilClick = {},
            onBitacoraClick = {},
            onEnciclopediaClick = {},
            onFavoritosClick = {},
            onComunidadClick = {},
            onPlantaClick = {}
        )
    }
}
