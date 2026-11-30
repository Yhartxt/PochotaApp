package com.yharim.pochota.ui.Screen.registro

data class registroUiState(
    val nombre: String = "",
    val usuario: String = "",
    val correo: String = "",
    val contraseña: String = "",
    val confirmarContraseña: String = "",
    val estaCargando: Boolean = false,
    val mensajeError: String? = null,
    val registroExitoso: Boolean = false
)
