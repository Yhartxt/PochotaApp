package com.yharim.pochota.features.favoritos.data.dto

import com.google.gson.annotations.SerializedName

data class FavoritoDto(
    @SerializedName("planta_id") val plantaId: Int?,
    @SerializedName("nombre_comun") val nombreComun: String?,
    @SerializedName("nombre_cientifico") val nombreCientifico: String?,
    @SerializedName("imagen") val imagen: String?
)

data class FavoritoRequestDto(
    @SerializedName("planta_id") val plantaId: Int
)

data class FavoritoDataDto(
    @SerializedName("usuario_id") val usuarioId: Int?,
    @SerializedName("planta_id") val plantaId: Int?
)
