package com.yharim.pochota.ui.Screen.publicacion

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.features.comunidad.domain.ComunidadRepository
import com.yharim.pochota.ui.Screen.enredadera.AutorPublicacionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@HiltViewModel
class CrearPublicacionViewModel @Inject constructor(
    private val comunidadRepository: ComunidadRepository
) : ViewModel() {
    var uiState by mutableStateOf(CrearPublicacionUiState())
        private set
    private var cargaImagen: Job? = null

    fun actualizarAutor(autor: AutorPublicacionUiState?) {
        uiState = uiState.copy(autor = autor)
    }

    fun actualizarContenido(texto: String) {
        if (uiState.estaPublicando) return
        uiState = uiState.copy(contenido = texto, errorContenido = null, mensajeError = null)
    }

    fun quitarImagen() {
        if (uiState.estaPublicando) return
        cargaImagen?.cancel()
        uiState = uiState.copy(
            imagenUri = null, imagenVistaPrevia = null, imagenLocal = null,
            estaPreparandoImagen = false, errorImagen = null
        )
    }

    fun imagenNoDisponible() {
        uiState = uiState.copy(
            errorImagen = "Por ahora solo se pueden publicar textos. Las imágenes llegarán pronto."
        )
    }

    /** Valida el borrador; no simula el envío ni activa una carga sin petición real. */
    fun validarPublicacion(): Boolean {
        if (uiState.estaPublicando || uiState.estaPreparandoImagen) return false
        val contenido = uiState.contenido.trim()
        val error = when {
            contenido.isEmpty() -> "Escribe el contenido de tu publicación."
            contenido.length < 3 -> "La publicación debe tener al menos 3 caracteres."
            else -> null
        }
        uiState = uiState.copy(errorContenido = error)
        return error == null
    }

    fun publicar() {
        if (uiState.estaPublicando) return
        if (!validarPublicacion()) return

        uiState = uiState.copy(estaPublicando = true, mensajeError = null)

        viewModelScope.launch {
            val resultado = comunidadRepository.crearPublicacion(
                contenido = uiState.contenido.trim(),
                foto = null
            )
            uiState = when (resultado) {
                // Solo tras confirmar: se limpia el borrador y se avisa a la pantalla.
                is ApiResult.Success ->
                    CrearPublicacionUiState(autor = uiState.autor, publicada = true)
                // En error se conserva el borrador completo.
                is ApiResult.Error ->
                    uiState.copy(estaPublicando = false, mensajeError = resultado.message)
                is ApiResult.Loading -> uiState
            }
        }
    }

    fun limpiarBorrador() {
        cargaImagen?.cancel()
        uiState = CrearPublicacionUiState(autor = uiState.autor)
    }
}

