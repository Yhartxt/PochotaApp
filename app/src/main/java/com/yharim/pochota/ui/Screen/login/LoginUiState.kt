package com.yharim.pochota.ui.Screen.login

data class LoginUiState(
    val correo: String = "",
    val contraseña: String = "",
    val estaCargando: Boolean = false,
    val mensajeError: String? = null,
    val sesionIniciada: Boolean = false
)
