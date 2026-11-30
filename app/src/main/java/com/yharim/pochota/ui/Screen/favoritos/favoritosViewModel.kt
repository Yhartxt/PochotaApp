package com.yharim.pochota.ui.Screen.favoritos

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.features.favoritos.domain.FavoritosRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class FavoritosViewModel @Inject constructor(
    private val favoritosRepository: FavoritosRepository
) : ViewModel() {

    var uiState by mutableStateOf(FavoritosUiState())
        private set

    init {
        // La lista siempre refleja la fuente compartida.
        viewModelScope.launch {
            favoritosRepository.favoritos.collect { lista ->
                uiState = uiState.copy(plantas = lista.map { it.toUi() })
            }
        }
        cargar(forzar = false)
    }

    fun reintentar() = cargar(forzar = true)

    private fun cargar(forzar: Boolean) {
        viewModelScope.launch {
            uiState = uiState.copy(estaCargando = true, mensajeError = null)
            val resultado = if (forzar) {
                favoritosRepository.cargar()
            } else {
                favoritosRepository.cargarSiHaceFalta()
            }
            uiState = uiState.copy(
                estaCargando = false,
                mensajeError = (resultado as? ApiResult.Error)?.message
            )
        }
    }
}
