package com.yharim.pochota.ui.Screen.detalleplanta

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class DetallePlantaViewModel : ViewModel() {
    var uiState by mutableStateOf(DetallePlantaUiState())
        private set

    /** Recibe el ID real tanto desde Enciclopedia como desde Favoritos. */
    fun seleccionarPlanta(plantaId: Int) {
        if (plantaId <= 0) {
            uiState = DetallePlantaUiState(mensajeError = "Identificador de planta no válido.")
            return
        }
        if (uiState.plantaId == plantaId) return
        // Limpiar la ficha anterior para no mostrar otra planta mientras se carga.
        uiState = DetallePlantaUiState(plantaId = plantaId)
        // TODO(API): iniciar aquí la carga con el Repository, todavía no implementado.
        // Activar estaCargando SOLO cuando exista una operación real.
    }

    fun cerrarDetalle() {
        uiState = DetallePlantaUiState()
        // TODO(API): cancelar la solicitud pendiente antes de salir.
    }

    // TODO(API): inyectar Repository y consultar GET /api/v1/plantas/:id (§3.2).
    // Ejecutar en viewModelScope, cancelar la petición anterior al cambiar de ID
    // y descartar respuestas que no correspondan al plantaId actual.
    // Publicar la ficha mapeada, estaCargando=false y mensajeError=null al completar.
    // En errores, finalizar la carga: 404 -> planta no disponible; 401 -> sesión;
    // problemas de conexión -> mensaje recuperable y reintento del mismo ID.
    // El reintento debe volver a consultar aunque el ID no cambie.
    //
    // TODO(API): consultar favoritos de la identidad autenticada (§4.1) y coordinar
    // una única fuente de favoritos para detalle, Enciclopedia y Favoritos.
    // El evento del corazón enviará POST /api/v1/favoritos { planta_id } o
    // DELETE /api/v1/favoritos/:planta_id (§4.2–4.3).
    // Usar actualizandoFavorito para impedir peticiones repetidas y errorFavorito
    // para informar un fallo sin ocultar la ficha. No cambiar esFavorita hasta
    // confirmar el resultado; propagar el cambio a ambos listados.
    //
    // No se incluyen respuestas ficticias ni guardado local que simule éxito.
}
