package com.yharim.pochota.ui.Screen.inicio

import androidx.annotation.DrawableRes

/** Datos que muestra Inicio; no representa un contrato de la API. */
data class InicioUiState(
    val favoritaDestacada: FavoritaInicioUiState? = null
)

data class FavoritaInicioUiState(
    val nombreComun: String,
    val nombreCientifico: String,
    val descripcion: String,
    val categoria: String,
    @param:DrawableRes val imagenRes: Int
)
