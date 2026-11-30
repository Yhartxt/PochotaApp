package com.yharim.pochota.features.enciclopedia.data.dto

import com.google.gson.annotations.SerializedName

data class CategoriaDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("nombre") val nombre: String?,
    @SerializedName("descripcion") val descripcion: String?
)

data class PlantaDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("nombre_comun") val nombreComun: String?,
    @SerializedName("nombre_cientifico") val nombreCientifico: String?,
    @SerializedName("imagen") val imagen: String?,
    @SerializedName("categorias") val categorias: List<CategoriaDto>?
)

data class PlantaDetalleDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("nombre_comun") val nombreComun: String?,
    @SerializedName("nombre_cientifico") val nombreCientifico: String?,
    @SerializedName("imagen") val imagen: String?,
    @SerializedName("habitat") val habitat: String?,
    @SerializedName("descripcion") val descripcion: String?,
    @SerializedName("recomendaciones") val recomendaciones: String?,
    @SerializedName("categorias") val categorias: List<CategoriaDto>?
)

data class PaginacionDto(
    @SerializedName("page") val page: Int?,
    @SerializedName("limit") val limit: Int?,
    @SerializedName("total") val total: Int?
)

/** El listado trae "pagination" junto a "data", por eso no usa ApiResponseDto. */
data class PlantasResponseDto(
    @SerializedName("status") val status: String?,
    @SerializedName("pagination") val pagination: PaginacionDto?,
    @SerializedName("data") val data: List<PlantaDto>?
)
