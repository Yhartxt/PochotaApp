package com.yharim.pochota.ui.Screen.enredadera

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class EnredaderaViewModel : ViewModel() {
    var uiState by mutableStateOf(EnredaderaUiState())
        private set

    /**
     * Recibe el listado confirmado y acumulado, conservando el orden del servidor.
     * No hace llamadas HTTP ni agrega publicaciones de demostración.
     */
    fun actualizarPublicacionesConfirmadas(
        publicaciones: List<PublicacionUiState>,
        paginaActual: Int,
        totalPublicaciones: Int
    ) {
        uiState = uiState.copy(
            publicaciones = publicaciones.distinctBy { it.id },
            paginaActual = paginaActual,
            totalPublicaciones = totalPublicaciones,
            estaCargando = false,
            mensajeError = null
        )
    }

    fun limpiarAlCerrarSesion() {
        uiState = EnredaderaUiState()
        // TODO(API): cancelar trabajos activos para ignorar respuestas de la sesión anterior.
    }

    // TODO(API): inyectar Repository y consultar GET /api/v1/publicaciones.
    // En el muro general NO enviar usuario_id; ese filtro corresponde al perfil.
    // page empieza en 1, limit=10 por defecto y máximo 30 (contrato §5.1).
    // Acumular páginas por ID, actualizar registros repetidos y respetar el orden
    // de fecha descendente del servidor. Al refrescar, reemplazar desde página 1.
    // Publicar estaCargando y mensajeError durante la operación real.
    // Si falla cargar más, conservar las tarjetas y reintentar la misma página;
    // impedir solicitudes duplicadas y no incrementar paginaActual antes del éxito.
    // 401 se resuelve en el flujo de sesión, sin almacenar JWT en este UiState.
    //
    // TODO(API): tras confirmar una nueva publicación en la próxima pantalla,
    // refrescar la primera página y el total. No simular una creación exitosa aquí.
    //
    // Navegación: onCrearPublicacionClick abrirá el formulario que falta construir.
    // onPublicacionClick(id) abrirá la próxima vista de publicación/comentarios.
    // El contrato incluye GET /publicaciones/:id/comentarios (§5.5), pero NO
    // documenta GET /publicaciones/:id: no inventar ese endpoint para el detalle.
    // Conservar la publicación seleccionada desde el listado al diseñar ese flujo.
    //
    // Esta pantalla no incorpora edición, moderación, reacciones ni borrado.
}
