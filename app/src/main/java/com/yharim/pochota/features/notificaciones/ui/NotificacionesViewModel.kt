package com.yharim.pochota.features.notificaciones.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.session.LimpiableAlCerrarSesion
import com.yharim.pochota.features.notificaciones.domain.NotificacionesRepository
import com.yharim.pochota.ui.Screen.notifiaciones.NotificacionesUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@HiltViewModel
class NotificacionesViewModel @Inject constructor(
    private val notificacionesRepository: NotificacionesRepository
) : ViewModel(), LimpiableAlCerrarSesion {

    var uiState by mutableStateOf(NotificacionesUiState())
        private set

    private var trabajoCarga: Job? = null

    init {
        cargar()
    }

    fun reintentar() = cargar()

    override fun limpiarAlCerrarSesion() {
        trabajoCarga?.cancel()
        uiState = NotificacionesUiState()
    }

    private fun cargar() {
        trabajoCarga?.cancel()
        uiState = uiState.copy(estaCargando = true, mensajeError = null)

        trabajoCarga = viewModelScope.launch {
            uiState = when (val resultado = notificacionesRepository.listar()) {
                // Un error no se trata como lista vacía: se conservan los avisos ya cargados.
                is ApiResult.Success -> uiState.copy(
                    notificaciones = resultado.data.map { it.toUi() }.distinctBy { it.id },
                    estaCargando = false,
                    mensajeError = null
                )
                is ApiResult.Error -> uiState.copy(
                    estaCargando = false,
                    mensajeError = resultado.message
                )
                is ApiResult.Loading -> uiState
            }
        }
    }
}
