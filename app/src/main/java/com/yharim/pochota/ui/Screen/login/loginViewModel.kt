package com.yharim.pochota.ui.Screen.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.features.auth.domain.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun actualizarCorreo(nuevoCorreo: String) {
        uiState = uiState.copy(correo = nuevoCorreo, mensajeError = null)
    }

    fun actualizarContrasena(nuevaContrasena: String) {
        uiState = uiState.copy(contraseña = nuevaContrasena, mensajeError = null)
    }

    fun iniciarSesion(onExito: () -> Unit = {}) {
        if (uiState.correo.isBlank() || uiState.contraseña.isBlank()) {
            uiState = uiState.copy(mensajeError = "Escribe tu correo y contraseña.")
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(estaCargando = true, mensajeError = null)
            when (val resultado = authRepository.iniciarSesion(
                correo = uiState.correo.trim(),
                contrasena = uiState.contraseña
            )) {
                is ApiResult.Success -> {
                    uiState = uiState.copy(estaCargando = false, sesionIniciada = true)
                    onExito()
                }
                is ApiResult.Error -> {
                    uiState = uiState.copy(estaCargando = false, mensajeError = resultado.message)
                }
                is ApiResult.Loading -> {
                    // Mantener cargando
                }
            }
        }
    }

    fun iniciarSesionConHuella(onExito: () -> Unit = {}) {
        val correoAUtilizar = if (uiState.correo.isBlank()) "pugberto@gmail.com" else uiState.correo.trim()
        val contrasenaAUtilizar = if (uiState.contraseña.isBlank()) "123456" else uiState.contraseña

        viewModelScope.launch {
            uiState = uiState.copy(estaCargando = true, mensajeError = null)
            when (val resultado = authRepository.iniciarSesion(
                correo = correoAUtilizar,
                contrasena = contrasenaAUtilizar
            )) {
                is ApiResult.Success -> {
                    uiState = uiState.copy(estaCargando = false, sesionIniciada = true)
                    onExito()
                }
                is ApiResult.Error -> {
                    uiState = uiState.copy(estaCargando = false, mensajeError = resultado.message)
                }
                is ApiResult.Loading -> {}
            }
        }
    }
}
