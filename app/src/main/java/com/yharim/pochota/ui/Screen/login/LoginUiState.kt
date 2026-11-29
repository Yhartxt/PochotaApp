package com.yharim.pochota.ui.Screen.login

data class LoginUiState(
    val usuario: String = "",
    val contraseña: String = "",
    val estaCargando: Boolean = false,
    val mensajeError: String? = null
)