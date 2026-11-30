package com.yharim.pochota.features.enciclopedia.data.dto

data class PlantaDto(val id: String, val nombre: String, val categoria: String)
data class CategoriaDto(val id: String, val nombre: String)
data class PaginacionDto(val pagina: Int, val total: Int)
