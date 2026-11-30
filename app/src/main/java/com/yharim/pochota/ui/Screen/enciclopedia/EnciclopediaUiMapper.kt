package com.yharim.pochota.ui.Screen.enciclopedia

import com.yharim.pochota.features.enciclopedia.domain.Categoria
import com.yharim.pochota.features.enciclopedia.domain.Planta
import com.yharim.pochota.features.enciclopedia.domain.PlantaDetalle
import com.yharim.pochota.ui.Screen.detalleplanta.FichaPlantaUiState

fun Categoria.toUi() = CategoriaEnciclopediaUiState(id = id, nombre = nombre)

fun Planta.toUi() = PlantaEnciclopediaUiState(
    id = id,
    nombreComun = nombreComun,
    nombreCientifico = nombreCientifico,
    categorias = categorias.map { it.toUi() },
    imagenUrl = imagen
)

fun PlantaDetalle.toFicha() = FichaPlantaUiState(
    id = id,
    nombreComun = nombreComun,
    nombreCientifico = nombreCientifico,
    descripcion = descripcion.takeIf { it.isNotBlank() },
    habitat = habitat,
    recomendaciones = recomendaciones,
    categorias = categorias.map { it.toUi() },
    imagenUrl = imagen
)
