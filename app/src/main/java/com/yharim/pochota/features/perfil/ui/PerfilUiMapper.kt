package com.yharim.pochota.features.perfil.ui

import com.yharim.pochota.features.perfil.domain.Perfil
import com.yharim.pochota.ui.Screen.perfil.PerfilUsuarioUiState

fun Perfil.toUi() = PerfilUsuarioUiState(
    id = id,
    nombreUsuario = nombreUsuario,
    biografia = biografia,
    fotoUrl = fotoPerfil
)
