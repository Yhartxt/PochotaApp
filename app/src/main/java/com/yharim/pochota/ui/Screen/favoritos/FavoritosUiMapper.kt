package com.yharim.pochota.ui.Screen.favoritos

import com.yharim.pochota.features.favoritos.domain.PlantaFavorita
import com.yharim.pochota.ui.Screen.enciclopedia.PlantaEnciclopediaUiState

fun PlantaFavorita.toUi() = PlantaEnciclopediaUiState(
    id = id,
    nombreComun = nombreComun,
    nombreCientifico = nombreCientifico,
    esFavorita = true,
    imagenUrl = imagen
)
