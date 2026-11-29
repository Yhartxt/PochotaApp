package com.yharim.pochota.ui.Screen.notifiaciones

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class NotificacionesViewModel : ViewModel() {
    var uiState by mutableStateOf(NotificacionesUiState())
        private set

    /** Datos ya obtenidos para el usuario actual, ordenados por el servidor. */
    fun actualizarNotificacionesConfirmadas(notificaciones: List<NotificacionUiState>) {
        uiState = uiState.copy(
            notificaciones = notificaciones.distinctBy { it.id },
            estaCargando = false,
            mensajeError = null
        )
    }

    fun limpiarAlCerrarSesion() {
        uiState = NotificacionesUiState()
        // TODO(API): cancelar solicitudes para no restaurar avisos de la sesión anterior.
    }

    // TODO(API): inyectar Repository; cargar GET /api/v1/usuarios/:id/notificaciones
    // al abrir esta pantalla desde la campana. Usar el ID de Usuario de la sesión
    // autenticada; el servidor verifica JWT y propiedad.
    // Publicar estaCargando/mensajeError durante la operación y finalizar la carga
    // tanto en éxito como en error. Reintentar sin borrar avisos ya disponibles.
    // No tratar 401, 403, 404 ni un fallo de conexión como una lista vacía.
    // Descartar respuestas de sesiones anteriores y recalcular fechaTexto al refrescar.
    //
    // Esta pantalla solo CONSULTA avisos: no navega a publicaciones, no marca leída
    // ni envía notificaciones. No se integra FCM/OneSignal ni se registra device_token.
}
