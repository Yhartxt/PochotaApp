package com.yharim.pochota.features.perfil.data.mapper

import com.yharim.pochota.features.perfil.data.dto.PerfilDto
import com.yharim.pochota.features.perfil.domain.Perfil

fun PerfilDto.toDomain(): Perfil? {
    val idPerfil = id ?: return null
    return Perfil(
        id = idPerfil,
        nombre = nombre.orEmpty(),
        nombreUsuario = nombreUsuario.orEmpty(),
        biografia = biografia.orEmpty(),
        fotoPerfil = fotoPerfil?.takeIf { it.isNotBlank() }
    )
}
