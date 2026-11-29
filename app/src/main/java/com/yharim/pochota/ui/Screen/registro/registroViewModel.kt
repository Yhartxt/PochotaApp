package com.yharim.pochota.ui.Screen.registro

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class RegistroViewModel : ViewModel() {

    var uiState by mutableStateOf(registroUiState())
        private set

    fun actualizarUsuario(valor: String) {
        uiState = uiState.copy(usuario = valor)
    }

    fun actualizarCorreo(valor: String) {
        uiState = uiState.copy(correo = valor)
    }

    fun actualizarContrasena(valor: String) {
        uiState = uiState.copy(contraseña = valor)
    }

    fun actualizarConfirmacion(valor: String) {
        uiState = uiState.copy(confirmarContraseña = valor)
    }
}