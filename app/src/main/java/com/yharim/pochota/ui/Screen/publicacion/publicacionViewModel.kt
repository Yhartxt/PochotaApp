package com.yharim.pochota.ui.Screen.publicacion

import android.content.ContentResolver
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.ui.Screen.enredadera.AutorPublicacionUiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class CrearPublicacionViewModel : ViewModel() {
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

    fun seleccionarImagen(uri: Uri, resolver: ContentResolver) {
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
                    estaPreparandoImagen = false
                )
            } catch (cancelada: CancellationException) {
                throw cancelada
            } catch (_: Exception) {
                // Si falla el reemplazo, conservar la imagen anterior.
                uiState = uiState.copy(
                    estaPreparandoImagen = false,
                    errorImagen = "No se pudo abrir la imagen. Elige otra fotografía."
                )
            }
        }
    }

    fun quitarImagen() {
        if (uiState.estaPublicando) return
        cargaImagen?.cancel()
        uiState = uiState.copy(
            imagenUri = null, imagenVistaPrevia = null, imagenLocal = null,
            estaPreparandoImagen = false, errorImagen = null
        )
    }

    /** Valida el borrador; no simula el envío ni activa una carga sin petición real. */
    fun validarPublicacion(): Boolean {
        if (uiState.estaPublicando || uiState.estaPreparandoImagen) return false
        val error = if (uiState.contenido.isBlank()) "Escribe el contenido de tu publicación." else null
        uiState = uiState.copy(errorContenido = error)
        return error == null
    }

    fun limpiarBorrador() {
        cargaImagen?.cancel()
        uiState = CrearPublicacionUiState(autor = uiState.autor)
    }

    // TODO(API): inyectar Repository y enviar después de validarPublicacion().
    // Activar estaPublicando durante la solicitud y desactivarlo en éxito o error.
    // No limpiar el borrador ante errores 400, 413 o de conexión.
    // Manejar 401 en el flujo de sesión; usar mensajeError para errores de envío.
    // SOLO tras 201: limpiarBorrador(), refrescar Enredadera y volver al muro.
    // La cancelación del Photo Picker no modifica la imagen seleccionada.
    //
    // El borrador y la imagen sobreviven a rotación si el contenedor conserva este
    // ViewModel. No se persisten tras muerte del proceso. Para futuras subidas en
    // segundo plano, resolver antes la duración del permiso de lectura de la URI.
    // Al cerrar sesión, limpiar el borrador y actualizarAutor(null).
}
