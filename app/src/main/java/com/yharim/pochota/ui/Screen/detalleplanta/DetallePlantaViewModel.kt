package com.yharim.pochota.ui.Screen.detalleplanta

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.features.enciclopedia.domain.PlantaRepository
import com.yharim.pochota.features.favoritos.domain.FavoritosRepository
import com.yharim.pochota.features.favoritos.domain.PlantaFavorita
import com.yharim.pochota.ui.Screen.enciclopedia.toFicha
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@HiltViewModel
class DetallePlantaViewModel @Inject constructor(
    private val plantaRepository: PlantaRepository,
    private val favoritosRepository: FavoritosRepository
) : ViewModel() {

    var uiState by mutableStateOf(DetallePlantaUiState())
        private set

    private var trabajoCarga: Job? = null
    private var idsFavoritos: Set<Int> = emptySet()

    init {
        viewModelScope.launch { favoritosRepository.cargarSiHaceFalta() }
        viewModelScope.launch {
            favoritosRepository.favoritos.collect { lista ->
                idsFavoritos = lista.map { it.id }.toSet()
                val ficha = uiState.planta ?: return@collect
                uiState = uiState.copy(planta = ficha.copy(esFavorita = ficha.id in idsFavoritos))
            }
        }
    }

    /** Recibe el ID real tanto desde Enciclopedia como desde Favoritos. */
    fun seleccionarPlanta(plantaId: Int) {
        if (plantaId <= 0) {
            uiState = DetallePlantaUiState(mensajeError = "Identificador de planta no válido.")
            return
        }
        if (uiState.plantaId == plantaId) return
        uiState = DetallePlantaUiState(plantaId = plantaId)
        cargar(plantaId)
    }

    fun reintentar() {
        uiState.plantaId?.let { cargar(it) }
    }

    fun cerrarDetalle() {
        trabajoCarga?.cancel()
        uiState = DetallePlantaUiState()
    }

    private fun cargar(plantaId: Int) {
        trabajoCarga?.cancel()
        uiState = uiState.copy(estaCargando = true, mensajeError = null)

        trabajoCarga = viewModelScope.launch {
            val resultado = plantaRepository.obtenerPlanta(plantaId)
            // Descarta la respuesta si el usuario ya abrió otra planta.
            if (uiState.plantaId != plantaId) return@launch

            uiState = when (resultado) {
                is ApiResult.Success -> uiState.copy(
                    planta = resultado.data.toFicha()
                        .copy(esFavorita = resultado.data.id in idsFavoritos),
                    estaCargando = false
                )
                is ApiResult.Error -> uiState.copy(
                    estaCargando = false,
                    mensajeError = resultado.message
                )
                is ApiResult.Loading -> uiState
            }
        }
    }

    fun alternarFavorito(plantaId: Int) {
        val ficha = uiState.planta ?: return
        if (ficha.id != plantaId || uiState.actualizandoFavorito) return

        uiState = uiState.copy(actualizandoFavorito = true, errorFavorito = null)

        viewModelScope.launch {
            val resultado = if (ficha.esFavorita) {
                favoritosRepository.quitar(plantaId)
            } else {
                favoritosRepository.agregar(
                    PlantaFavorita(
                        id = ficha.id,
                        nombreComun = ficha.nombreComun,
                        nombreCientifico = ficha.nombreCientifico,
                        imagen = ficha.imagenUrl
                    )
                )
            }
            uiState = uiState.copy(
                actualizandoFavorito = false,
                errorFavorito = (resultado as? ApiResult.Error)?.message
            )
        }
    }
}
