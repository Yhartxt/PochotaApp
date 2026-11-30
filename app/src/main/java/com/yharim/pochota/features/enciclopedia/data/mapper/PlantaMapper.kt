package com.yharim.pochota.features.enciclopedia.data.mapper

import com.yharim.pochota.features.enciclopedia.data.dto.CategoriaDto
import com.yharim.pochota.features.enciclopedia.data.dto.PlantaDetalleDto
import com.yharim.pochota.features.enciclopedia.data.dto.PlantaDto
import com.yharim.pochota.features.enciclopedia.domain.Categoria
import com.yharim.pochota.features.enciclopedia.domain.Planta
import com.yharim.pochota.features.enciclopedia.domain.PlantaDetalle

fun CategoriaDto.toDomain(): Categoria? =
    id?.let { Categoria(id = it, nombre = nombre.orEmpty()) }

fun PlantaDto.toDomain(): Planta? {
    val idPlanta = id ?: return null
    return Planta(
        id = idPlanta,
        nombreComun = nombreComun.orEmpty(),
        nombreCientifico = nombreCientifico.orEmpty(),
        imagen = imagen?.takeIf { it.isNotBlank() },
        categorias = categorias.orEmpty().mapNotNull { it.toDomain() }
    )
}

fun PlantaDetalleDto.toDomain(): PlantaDetalle? {
    val idPlanta = id ?: return null
    return PlantaDetalle(
        id = idPlanta,
        nombreComun = nombreComun.orEmpty(),
        nombreCientifico = nombreCientifico.orEmpty(),
        imagen = imagen?.takeIf { it.isNotBlank() },
        habitat = habitat?.takeIf { it.isNotBlank() },
        descripcion = descripcion.orEmpty(),
        recomendaciones = recomendaciones?.takeIf { it.isNotBlank() },
        categorias = categorias.orEmpty().mapNotNull { it.toDomain() }
    )
}
