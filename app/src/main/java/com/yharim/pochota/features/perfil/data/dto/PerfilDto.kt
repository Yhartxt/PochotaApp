package com.yharim.pochota.features.perfil.data.dto

import com.google.gson.annotations.SerializedName

data class PerfilDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("nombre") val nombre: String?,
    @SerializedName("nombre_usuario") val nombreUsuario: String?,
    @SerializedName("biografia") val biografia: String?,
    @SerializedName("foto_perfil") val fotoPerfil: String?
)

data class PerfilPatchRequestDto(
    @SerializedName("biografia") val biografia: String
)
