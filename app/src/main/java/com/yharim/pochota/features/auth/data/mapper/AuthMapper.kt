package com.yharim.pochota.features.auth.data.mapper

import com.yharim.pochota.features.auth.data.dto.LoginDataDto
import com.yharim.pochota.features.auth.data.dto.RegistroDataDto
import com.yharim.pochota.features.auth.domain.Usuario

fun LoginDataDto.toDomain(idUsuario: Int): Usuario = Usuario(
    id = idUsuario,
    nombre = nombre.orEmpty(),
    nombreUsuario = nombreUsuario.orEmpty(),
    rol = rol ?: "usuario"
)

fun RegistroDataDto.toDomain(idUsuario: Int): Usuario = Usuario(
    id = idUsuario,
    nombre = nombre.orEmpty(),
    nombreUsuario = nombreUsuario.orEmpty(),
    rol = rol ?: "usuario"
)
