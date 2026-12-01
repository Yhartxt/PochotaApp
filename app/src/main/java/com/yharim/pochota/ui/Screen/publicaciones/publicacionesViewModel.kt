package com.yharim.pochota.ui.Screen.publicaciones

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.features.comunidad.domain.ComunidadRepository
import com.yharim.pochota.features.comunidad.ui.toUi
import com.yharim.pochota.ui.Screen.enredadera.PublicacionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@HiltViewModel
class DetallePublicacionViewModel @Inject constructor(
    private val comunidadRepository: ComunidadRepository
) : ViewModel() {

    var uiState by mutableStateOf(DetallePublicacionUiState())
        private set

    private var trabajoComentarios: Job? = null
    private var trabajoEnvio: Job? = null

    /** La API no tiene GET /publicaciones/{id}: se toma la publicación ya cargada en el muro. */
    fun abrirPublicacion(publicacionId: Int) {
        if (uiState.publicacion?.id == publicacionId) return
        val publicacion = comunidadRepository.buscarPublicacion(publicacionId)
        if (publicacion == null) {
            uiState = DetallePublicacionUiState(
                errorCargaComentarios = "Esta publicación ya no está disponible. Vuelve al muro."
            )
            return
        }
        seleccionarPublicacion(publicacion.toUi())
    }

    fun seleccionarPublicacion(publicacion: PublicacionUiState) {
        val esOtra = uiState.publicacion?.id != publicacion.id
        uiState = if (esOtra) {
            // No mezclar comentarios ni borradores entre publicaciones distintas.
            DetallePublicacionUiState(publicacion = publicacion)
        } else {
            uiState.copy(publicacion = publicacion)
        }
        if (esOtra) cargarComentarios(publicacion.id)
    }

    fun reintentarComentarios() {
        uiState.publicacion?.let { cargarComentarios(it.id) }
    }

    fun actualizarComentario(texto: String) {
        if (uiState.estaEnviandoComentario) return
        uiState = uiState.copy(comentario = texto, errorComentario = null, errorEnvio = null)
    }

    /** Validación local: no inserta comentarios ni simula un envío exitoso. */
    fun validarComentario(): Boolean {
        if (uiState.estaEnviandoComentario) return false
        val error = when {
            uiState.publicacion == null -> "Abre una publicación para comentar."
            uiState.comentario.isBlank() -> "Escribe un comentario."
            uiState.longitudComentario > MAX_CARACTERES_COMENTARIO ->
                "El comentario no puede superar los 500 caracteres."
            else -> null
        }
        uiState = uiState.copy(errorComentario = error)
        return error == null
    }

    fun enviarComentario() {
        val publicacion = uiState.publicacion ?: return
        if (uiState.estaEnviandoComentario) return

        val texto = uiState.comentario.trim()
        uiState = uiState.copy(estaEnviandoComentario = true, errorEnvio = null)

        trabajoEnvio = viewModelScope.launch {
            val resultado = comunidadRepository.crearComentario(publicacion.id, texto)
            if (uiState.publicacion?.id != publicacion.id) return@launch

            when (resultado) {
                is ApiResult.Success -> {
                    // Solo tras confirmar: limpia el campo y recarga los comentarios.
                    uiState = uiState.copy(comentario = "", estaEnviandoComentario = false)
                    cargarComentarios(publicacion.id)
                }
                is ApiResult.Error -> {
                    // El borrador se conserva para que no se pierda lo escrito.
                    uiState = uiState.copy(
                        estaEnviandoComentario = false,
                        errorEnvio = resultado.message
                    )
                }
                is ApiResult.Loading -> {}
            }
        }
    }

    private fun cargarComentarios(publicacionId: Int) {
        trabajoComentarios?.cancel()
        uiState = uiState.copy(estanCargandoComentarios = true, errorCargaComentarios = null)

        trabajoComentarios = viewModelScope.launch {
            val resultado = comunidadRepository.listarComentarios(publicacionId)
            if (uiState.publicacion?.id != publicacionId) return@launch

            uiState = when (resultado) {
                is ApiResult.Success -> uiState.copy(
                    comentarios = resultado.data.map { it.toUi() },
                    estanCargandoComentarios = false
                )
                is ApiResult.Error -> uiState.copy(
                    estanCargandoComentarios = false,
                    errorCargaComentarios = resultado.message
                )
                is ApiResult.Loading -> uiState
            }
        }
    }

    fun limpiarAlCerrarSesion() {
        trabajoComentarios?.cancel()
        trabajoEnvio?.cancel()
        uiState = DetallePublicacionUiState()
    }
}

