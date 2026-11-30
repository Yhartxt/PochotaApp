package com.yharim.pochota.features.favoritos.data.mapper

import com.yharim.pochota.features.favoritos.data.dto.FavoritoDto
import com.yharim.pochota.features.favoritos.domain.PlantaFavorita

fun FavoritoDto.toDomain(): PlantaFavorita? {
    val id = plantaId ?: return null
    return PlantaFavorita(
        id = id,
        nombreComun = nombreComun.orEmpty(),
        nombreCientifico = nombreCientifico.orEmpty(),
        imagen = imagen?.takeIf { it.isNotBlank() }
    )
}
