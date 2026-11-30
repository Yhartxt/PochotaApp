package com.yharim.pochota.features.auth.domain

data class Usuario(
    val id: Int,
    val nombre: String,
    val nombreUsuario: String,
    val rol: String
)