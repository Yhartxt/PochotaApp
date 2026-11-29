package com.yharim.pochota.ui.Screen.favoritos

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.yharim.pochota.ui.Screen.enciclopedia.PlantaEnciclopediaUiState

class FavoritosViewModel : ViewModel() {
    var uiState by mutableStateOf(FavoritosUiState())
        private set

    /**
     * Recibe la colección completa y confirmada del usuario actual.
     * No realiza peticiones ni simula guardar/eliminar favoritos.
     */
    fun actualizarFavoritosConfirmados(plantas: List<PlantaEnciclopediaUiState>) {
        uiState = uiState.copy(
            plantas = plantas.filter { it.esFavorita }.distinctBy { it.id },
            estaCargando = false,
            mensajeError = null
        )
    }

    fun limpiarAlCerrarSesion() {
        uiState = FavoritosUiState()
        // TODO(API): cancelar operaciones pendientes para que ninguna respuesta de
        // la sesión anterior pueda volver a llenar la lista de otro usuario.
    }

    // TODO(API): inyectar Repository y observar una fuente compartida de favoritos
    // por usuario, la misma que usan Enciclopedia y DetallePlanta.
    // Cargar GET /api/v1/usuarios/:id/favoritos (§4.1) con la identidad autenticada.
    // Publicar estaCargando y mensajeError a partir de la petición real.
    // Ante error conservar los datos previos; permitir reintentar la carga.
    // Diferenciar 401 (sesión), 403 (acceso) y fallos de red de una lista vacía.
    //
    // TODO(API): tras confirmar POST /favoritos o DELETE /favoritos/:planta_id
    // actualizar la fuente compartida y entregar aquí la lista resultante.
    // Si falla una baja, conservar la planta. No retirar antes de confirmar.
    // No usar la página visible de Enciclopedia como si fueran todos los favoritos.
    //
    // El clic en una tarjeta pasa su id al detalle compartido:
    // DetallePlantaViewModel.seleccionarPlanta(id), con origen FAVORITOS.
}
