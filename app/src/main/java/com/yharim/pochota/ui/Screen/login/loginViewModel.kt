package com.yharim.pochota.ui.Screen.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.storage.TokenStore
import com.yharim.pochota.features.auth.domain.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val tokenStore: TokenStore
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
        viewModelScope.launch {
            val correoGuardado = tokenStore.correoGuardado.first()
            val contrasenaGuardada = tokenStore.contrasenaGuardada.first()

            val correoAUtilizar = uiState.correo.takeIf { it.isNotBlank() }
                ?: correoGuardado
                ?: ""
            val contrasenaAUtilizar = uiState.contraseña.takeIf { it.isNotBlank() }
                ?: contrasenaGuardada
                ?: ""

            if (correoAUtilizar.isBlank() || contrasenaAUtilizar.isBlank()) {
                uiState = uiState.copy(
                    estaCargando = false,
                    mensajeError = "Inicia sesión con correo y contraseña al menos una vez antes de usar la huella."
                )
                return@launch
            }

            uiState = uiState.copy(estaCargando = true, mensajeError = null)
            when (val resultado = authRepository.iniciarSesion(
                correo = correoAUtilizar.trim(),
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
