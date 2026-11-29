package com.yharim.pochota.ui.Screen.perfil

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class PerfilViewModel : ViewModel() {
    var uiState by mutableStateOf(PerfilUiState())
        private set
    private var usuarioSesionId: Int? = null

    /** Llamar desde la sesión autenticada, nunca desde la selección de otro usuario. */
    fun establecerUsuarioDeSesion(usuarioId: Int) {
        require(usuarioId > 0)
        if (usuarioSesionId == usuarioId) return
        usuarioSesionId = usuarioId
        uiState = PerfilUiState()
        // TODO(API): consultar aquí el perfil propio. Activar carga durante la petición real.
    }

    fun recibirPerfilConfirmado(perfil: PerfilUsuarioUiState) {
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
            biografia = texto, errorBiografia = null, errorGuardado = null, cambiosGuardados = false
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

    /** Llamar únicamente tras confirmar PATCH exitoso para el usuario actual. */
    fun confirmarBiografiaGuardada(usuarioId: Int, biografiaConfirmada: String) {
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
        usuarioSesionId = null
        uiState = PerfilUiState()
        // TODO(API): cancelar cargas y guardados de la sesión anterior.
    }

    // TODO(API): inyectar Repository con la identidad autenticada. No recibir un
    // ID de perfil ajeno desde navegación. GET/PATCH usan usuarioSesionId.
    // Tras validarBiografia(), capturar el texto y enviar SOLO { biografia }.
    // Activar estaGuardando durante la operación para bloquear envíos repetidos.
    // SOLO tras 200: confirmarBiografiaGuardada con el valor confirmado.
    // Ante error 400/403/404 o de red, conservar el borrador y mostrar errorGuardado;
    // finalizar siempre la carga. Tratar 401 mediante el flujo de sesión.
    // Ignorar respuestas de otra sesión y propagar la nueva biografía al estado
    // compartido del perfil. Este ViewModel aún no guarda datos por red ni en disco.
}
