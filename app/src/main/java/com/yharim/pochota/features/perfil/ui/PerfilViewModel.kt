package com.yharim.pochota.features.perfil.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.features.perfil.domain.PerfilRepository
import com.yharim.pochota.ui.Screen.perfil.MAX_CARACTERES_BIOGRAFIA
import com.yharim.pochota.ui.Screen.perfil.PerfilUiState
import com.yharim.pochota.ui.Screen.perfil.PerfilUsuarioUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@HiltViewModel
class PerfilViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository
) : ViewModel() {

    var uiState by mutableStateOf(PerfilUiState())
        private set

    private var usuarioSesionId: Int? = null
    private var trabajoCarga: Job? = null

    init {
        cargarPerfil()
    }

    fun cargarPerfil() {
        trabajoCarga?.cancel()
        uiState = uiState.copy(estaCargando = true, errorCarga = null)

        trabajoCarga = viewModelScope.launch {
            when (val resultado = perfilRepository.obtenerPerfilPropio()) {
                is ApiResult.Success -> {
                    val perfil = resultado.data.toUi()
                    usuarioSesionId = perfil.id
                    recibirPerfilConfirmado(perfil)
                }
                is ApiResult.Error -> uiState = uiState.copy(
                    estaCargando = false,
                    errorCarga = resultado.message
                )
                is ApiResult.Loading -> {}
            }
        }
    }

    private fun recibirPerfilConfirmado(perfil: PerfilUsuarioUiState) {
        if (perfil.id != usuarioSesionId) return
        // Una recarga no debe sobrescribir la biografía que el usuario está editando.
        val conservarBorrador = uiState.perfil?.id == perfil.id && uiState.hayCambios
        uiState = uiState.copy(
            perfil = perfil,
            biografia = if (conservarBorrador) uiState.biografia else perfil.biografia,
            estaCargando = false,
            errorCarga = null
        )
    }

    fun actualizarBiografia(texto: String) {
        if (uiState.perfil == null || uiState.estaCargando || uiState.estaGuardando) return
        uiState = uiState.copy(
            biografia = texto,
            errorBiografia = null,
            errorGuardado = null,
            cambiosGuardados = false
        )
    }

    fun validarBiografia(): Boolean {
        if (uiState.estaCargando || uiState.estaGuardando) return false
        val error = when {
            uiState.perfil == null || usuarioSesionId == null ||
                uiState.perfil?.id != usuarioSesionId -> "No se pudo identificar tu perfil."
            uiState.longitudBiografia > MAX_CARACTERES_BIOGRAFIA ->
                "La biografía no puede superar los 250 caracteres."
            else -> null
        }
        uiState = uiState.copy(errorBiografia = error)
        return error == null && uiState.hayCambios
    }

    /** Se llama después de validarBiografia(). Envía SOLO { biografia }. */
    fun guardarBiografia() {
        val perfilId = uiState.perfil?.id ?: return
        if (uiState.estaGuardando) return

        val texto = uiState.biografia
        uiState = uiState.copy(estaGuardando = true, errorGuardado = null, cambiosGuardados = false)

        viewModelScope.launch {
            when (val resultado = perfilRepository.actualizarBiografia(texto)) {
                // Solo tras confirmar el servidor se actualiza el perfil mostrado.
                is ApiResult.Success -> confirmarBiografiaGuardada(perfilId, resultado.data.biografia)
                // En error se conserva el borrador para que no se pierda lo escrito.
                is ApiResult.Error -> uiState = uiState.copy(
                    estaGuardando = false,
                    errorGuardado = resultado.message
                )
                is ApiResult.Loading -> {}
            }
        }
    }

    private fun confirmarBiografiaGuardada(usuarioId: Int, biografiaConfirmada: String) {
        if (usuarioId != usuarioSesionId || uiState.perfil?.id != usuarioId) return
        uiState = uiState.copy(
            perfil = uiState.perfil?.copy(biografia = biografiaConfirmada),
            biografia = biografiaConfirmada,
            estaGuardando = false,
            errorBiografia = null,
            errorGuardado = null,
            cambiosGuardados = true
        )
    }

    fun limpiarAlCerrarSesion() {
        trabajoCarga?.cancel()
        usuarioSesionId = null
        uiState = PerfilUiState()
    }
}
