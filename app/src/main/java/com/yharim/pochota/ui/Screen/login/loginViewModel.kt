package com.yharim.pochota.ui.Screen.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun actualizarUsuario(nuevoUsuario: String) {
        uiState = uiState.copy(usuario = nuevoUsuario)
    }

    fun actualizarContrasena(nuevaContrasena: String) {
        uiState = uiState.copy(contraseña = nuevaContrasena)
    }
}