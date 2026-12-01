package com.yharim.pochota.features.perfil.domain

data class Perfil(
    val id: Int,
    val nombre: String,
    val nombreUsuario: String,
    val biografia: String,
    val fotoPerfil: String?
)
