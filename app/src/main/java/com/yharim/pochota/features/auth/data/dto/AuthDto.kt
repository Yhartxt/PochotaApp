package com.yharim.pochota.features.auth.data.dto

import com.google.gson.annotations.SerializedName

data class LoginRequestDto(
    @SerializedName("correo") val correo: String,
    @SerializedName("contrasena") val contrasena: String
)

data class LoginDataDto(
    @SerializedName("token") val token: String?,
    @SerializedName("usuario_id") val usuarioId: Int?,
    @SerializedName("nombre") val nombre: String?,
    @SerializedName("nombre_usuario") val nombreUsuario: String?,
    @SerializedName("rol") val rol: String?
)
data class RegistroRequestDto(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("correo") val correo: String,
    @SerializedName("contrasena") val contrasena: String,
    @SerializedName("nombre_usuario") val nombreUsuario: String
)

data class RegistroDataDto(
    @SerializedName("usuario_id") val usuarioId: Int?,
    @SerializedName("nombre") val nombre: String?,
    @SerializedName("correo") val correo: String?,
    @SerializedName("nombre_usuario") val nombreUsuario: String?,
    @SerializedName("rol") val rol: String?
)