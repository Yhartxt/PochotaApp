package com.yharim.pochota.ui.Screen.registro

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.features.auth.domain.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class RegistroViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    var uiState by mutableStateOf(registroUiState())
        private set

    fun actualizarNombre(valor: String) {
        uiState = uiState.copy(nombre = valor, mensajeError = null)
    }

    fun actualizarUsuario(valor: String) {
        uiState = uiState.copy(usuario = valor, mensajeError = null)
    }

    fun actualizarCorreo(valor: String) {
        uiState = uiState.copy(correo = valor, mensajeError = null)
    }

    fun actualizarContrasena(valor: String) {
        uiState = uiState.copy(contraseña = valor, mensajeError = null)
    }

    fun actualizarConfirmacion(valor: String) {
        uiState = uiState.copy(confirmarContraseña = valor, mensajeError = null)
    }

    fun registrar(onExito: () -> Unit = {}) {
        if (uiState.estaCargando) return

        val error = validar()
        if (error != null) {
            uiState = uiState.copy(mensajeError = error)
            return
        }

        uiState = uiState.copy(estaCargando = true, mensajeError = null)

        viewModelScope.launch {
            when (val resultado = authRepository.registrar(
                nombre = uiState.nombre.trim(),
                nombreUsuario = uiState.usuario.trim(),
                correo = uiState.correo.trim().lowercase(),
                contrasena = uiState.contraseña
            )) {
                is ApiResult.Success -> {
                    uiState = uiState.copy(
                        estaCargando = false,
                        registroExitoso = true
                    )
                    onExito()
                }
                is ApiResult.Error -> {
                    uiState = uiState.copy(
                        estaCargando = false,
                        mensajeError = resultado.message
                    )
                }
                is ApiResult.Loading -> {
                    // Mantener cargando
                }
            }
        }
    }

    private fun validar(): String? = when {
        uiState.nombre.isBlank() || uiState.usuario.isBlank() ||
                uiState.correo.isBlank() || uiState.contraseña.isBlank() ->
            "Completa todos los campos."
        uiState.nombre.trim().length < 2 ->
            "El nombre debe tener al menos 2 caracteres."
        uiState.usuario.trim().length < 3 ->
            "El usuario debe tener al menos 3 caracteres."
        !uiState.correo.contains("@") ->
            "Escribe un correo válido."
        uiState.contraseña.length < 6 ->
            "La contraseña debe tener al menos 6 caracteres."
        uiState.contraseña != uiState.confirmarContraseña ->
            "Las contraseñas no coinciden."
        else -> null
    }
}
