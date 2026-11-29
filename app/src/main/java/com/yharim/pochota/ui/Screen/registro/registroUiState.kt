package com.yharim.pochota.ui.Screen.registro

data class registroUiState(
    val usuario: String = "",
    val correo: String = "",
    val contraseña: String = "",
    val confirmarContraseña: String = "",
    val estaCargando: Boolean = false,
    val mensajeError: String? = null
)