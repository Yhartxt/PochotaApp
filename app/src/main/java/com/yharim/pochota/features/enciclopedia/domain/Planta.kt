package com.yharim.pochota.features.enciclopedia.domain

data class Categoria(val id: Int, val nombre: String)

data class Planta(
    val id: Int,
    val nombreComun: String,
    val nombreCientifico: String,
    val imagen: String?,
    val categorias: List<Categoria>
)

data class PlantaDetalle(
    val id: Int,
    val nombreComun: String,
    val nombreCientifico: String,
    val imagen: String?,
    val habitat: String?,
    val descripcion: String,
    val recomendaciones: String?,
    val categorias: List<Categoria>
)

data class PaginaPlantas(
    val plantas: List<Planta>,
    val pagina: Int,
    val limite: Int,
    val total: Int
)
