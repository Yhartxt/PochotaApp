package com.yharim.pochota.ui.Screen.publicacion

import android.content.ContentResolver
import android.net.Uri
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.network.ApiResult
import com.yharim.pochota.core.network.subirImagenACloudinary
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

    fun seleccionarImagen(resolver: ContentResolver, uri: Uri) {
        if (uiState.estaPublicando) return
        cargaImagen?.cancel()
        uiState = uiState.copy(estaPreparandoImagen = true, errorImagen = null)
        cargaImagen = viewModelScope.launch {
            try {
                val miniatura = cargarMiniaturaPublicacion(resolver, uri)
                uiState = uiState.copy(
                    imagenUri = uri,
                    imagenVistaPrevia = miniatura,
                    imagenLocal = null,
                    estaPreparandoImagen = false,
                    errorImagen = null
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    estaPreparandoImagen = false,
                    errorImagen = "No se pudo preparar la imagen: ${e.localizedMessage}"
                )
            }
        }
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

    fun publicar(resolver: ContentResolver) {
        if (uiState.estaPublicando) return
        if (!validarPublicacion()) return

        uiState = uiState.copy(estaPublicando = true, mensajeError = null)

        viewModelScope.launch {
            Log.d("PochotaPublicar", "Iniciando proceso de publicación...")
            val resultadoSubida = uiState.imagenUri?.let { uri ->
                Log.d("PochotaPublicar", "Subiendo URI a Cloudinary: $uri")
                subirImagenACloudinary(resolver, uri)
            }

            if (uiState.imagenUri != null && (resultadoSubida == null || resultadoSubida.isFailure)) {
                val detalleError = resultadoSubida?.exceptionOrNull()?.message
                    ?: "No se pudo procesar la imagen. Inténtalo de nuevo."
                Log.e("PochotaPublicar", "Fallo al subir imagen: $detalleError")
                uiState = uiState.copy(
                    estaPublicando = false,
                    mensajeError = detalleError
                )
                return@launch
            }

            val urlImagen = resultadoSubida?.getOrNull()
            Log.d("PochotaPublicar", "URL obtenida de Cloudinary: $urlImagen")

            val resultado = comunidadRepository.crearPublicacion(
                contenido = uiState.contenido.trim(),
                foto = urlImagen
            )
            uiState = when (resultado) {
                is ApiResult.Success -> {
                    Log.d("PochotaPublicar", "Publicación creada con éxito en el backend.")
                    CrearPublicacionUiState(autor = uiState.autor, publicada = true)
                }
                is ApiResult.Error -> {
                    Log.e("PochotaPublicar", "Error del backend al crear publicación: ${resultado.message}")
                    uiState.copy(estaPublicando = false, mensajeError = resultado.message)
                }
                is ApiResult.Loading -> uiState
            }
        }
    }

    fun limpiarBorrador() {
        cargaImagen?.cancel()
        uiState = CrearPublicacionUiState(autor = uiState.autor)
    }
}

