package com.yharim.pochota.ui.Screen.enciclopedia

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.features.enciclopedia.domain.PlantaRepository
import com.yharim.pochota.features.favoritos.domain.FavoritosRepository
import com.yharim.pochota.features.favoritos.domain.PlantaFavorita
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@HiltViewModel
class EnciclopediaViewModel @Inject constructor(
    private val plantaRepository: PlantaRepository,
    private val favoritosRepository: FavoritosRepository
) : ViewModel() {

    var uiState by mutableStateOf(EnciclopediaUiState())
        private set

    private var trabajoCarga: Job? = null
    private var idsFavoritos: Set<Int> = emptySet()
    private val favoritosEnCurso = mutableSetOf<Int>()

    init {
        cargarCategorias()
        trabajoCarga = viewModelScope.launch { pedirPagina(1) }
        observarFavoritos()
    }

    fun actualizarBusqueda(texto: String) {
        if (texto == uiState.busqueda) return
        uiState = uiState.copy(busqueda = texto)
        // Espera 400 ms sin teclear antes de consultar, y descarta la consulta anterior.
        trabajoCarga?.cancel()
        trabajoCarga = viewModelScope.launch {
            delay(400)
            pedirPagina(1)
        }
    }

    fun seleccionarCategoria(categoriaId: Int?) {
        if (categoriaId == uiState.categoriaSeleccionadaId) return
        uiState = uiState.copy(categoriaSeleccionadaId = categoriaId)
        trabajoCarga?.cancel()
        trabajoCarga = viewModelScope.launch { pedirPagina(1) }
    }

    fun cargarMas() {
        val hayMas = uiState.plantas.size < uiState.totalPlantas
        if (trabajoCarga?.isActive == true || !hayMas) return
        trabajoCarga = viewModelScope.launch { pedirPagina(uiState.paginaActual + 1) }
    }

    fun reintentar() {
        trabajoCarga?.cancel()
        trabajoCarga = viewModelScope.launch { pedirPagina(1) }
    }

    private fun cargarCategorias() {
        viewModelScope.launch {
            val resultado = plantaRepository.obtenerCategorias()
            if (resultado is ApiResult.Success) {
                uiState = uiState.copy(categorias = resultado.data.map { it.toUi() })
            }
        }
    }

    private suspend fun pedirPagina(pagina: Int) {
        uiState = uiState.copy(estaCargando = true, mensajeError = null)

        val resultado = plantaRepository.listarPlantas(
            buscar = uiState.busqueda,
            categoriaId = uiState.categoriaSeleccionadaId,
            pagina = pagina,
            limite = uiState.limitePagina
        )

        uiState = when (resultado) {
            is ApiResult.Success -> {
                val nuevas = resultado.data.plantas.map {
                    it.toUi().copy(esFavorita = it.id in idsFavoritos)
                }
                uiState.copy(
                    plantas = if (pagina == 1) nuevas else uiState.plantas + nuevas,
                    paginaActual = pagina,
                    totalPlantas = resultado.data.total,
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

    private fun observarFavoritos() {
        viewModelScope.launch { favoritosRepository.cargarSiHaceFalta() }
        viewModelScope.launch {
            favoritosRepository.favoritos.collect { lista ->
                idsFavoritos = lista.map { it.id }.toSet()
                uiState = uiState.copy(
                    plantas = uiState.plantas.map { it.copy(esFavorita = it.id in idsFavoritos) }
                )
            }
        }
    }

    fun alternarFavorito(plantaId: Int) {
        val planta = uiState.plantas.firstOrNull { it.id == plantaId } ?: return
        if (!favoritosEnCurso.add(plantaId)) return // ya hay una petición para esta planta

        viewModelScope.launch {
            val resultado = if (planta.esFavorita) {
                favoritosRepository.quitar(plantaId)
            } else {
                favoritosRepository.agregar(
                    PlantaFavorita(
                        id = planta.id,
                        nombreComun = planta.nombreComun,
                        nombreCientifico = planta.nombreCientifico,
                        imagen = planta.imagenUrl
                    )
                )
            }
            favoritosEnCurso.remove(plantaId)
            if (resultado is ApiResult.Error) {
                uiState = uiState.copy(mensajeError = resultado.message)
            }
        }
    }
}
