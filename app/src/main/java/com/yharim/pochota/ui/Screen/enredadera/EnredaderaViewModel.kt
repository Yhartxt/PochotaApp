package com.yharim.pochota.features.comunidad.ui.enredadera

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.features.comunidad.domain.ComunidadRepository
import com.yharim.pochota.features.comunidad.ui.toUi
import com.yharim.pochota.ui.Screen.enredadera.EnredaderaUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@HiltViewModel
class EnredaderaViewModel @Inject constructor(
    private val comunidadRepository: ComunidadRepository
) : ViewModel() {

    var uiState by mutableStateOf(EnredaderaUiState())
        private set

    private var trabajoCarga: Job? = null

    init {
        recargar()
        // Si se publica o se comenta en otra pantalla, vuelve a la página 1.
        viewModelScope.launch {
            comunidadRepository.cambios.collect { recargar() }
        }
    }

    fun cargarMas() {
        val hayMas = uiState.publicaciones.size < uiState.totalPublicaciones
        if (trabajoCarga?.isActive == true || !hayMas) return
        trabajoCarga = viewModelScope.launch { pedirPagina(uiState.paginaActual + 1) }
    }

    /** Si ya hay tarjetas, reintenta la página siguiente; si no, vuelve a empezar. */
    fun reintentar() {
        if (uiState.publicaciones.isEmpty()) recargar() else cargarMas()
    }

    fun limpiarAlCerrarSesion() {
        trabajoCarga?.cancel()
        uiState = EnredaderaUiState()
    }

    private fun recargar() {
        trabajoCarga?.cancel()
        trabajoCarga = viewModelScope.launch { pedirPagina(1) }
    }

    private suspend fun pedirPagina(pagina: Int) {
        uiState = uiState.copy(estaCargando = true, mensajeError = null)

        val resultado = comunidadRepository.listarPublicaciones(pagina, uiState.limitePagina)

        uiState = when (resultado) {
            is ApiResult.Success -> {
                val nuevas = resultado.data.publicaciones.map { it.toUi() }
                uiState.copy(
                    publicaciones = if (pagina == 1) {
                        nuevas
                    } else {
                        (uiState.publicaciones + nuevas).distinctBy { it.id }
                    },
                    paginaActual = pagina,
                    totalPublicaciones = resultado.data.total,
                    estaCargando = false
                )
            }
            is ApiResult.Error -> uiState.copy(
                estaCargando = false,
                mensajeError = resultado.message
            )
            is ApiResult.Loading -> uiState
        }
    }
}


