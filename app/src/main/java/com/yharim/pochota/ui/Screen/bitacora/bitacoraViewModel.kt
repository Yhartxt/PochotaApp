package com.yharim.pochota.ui.Screen.bitacora

import android.content.ContentResolver
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.ui.Screen.publicacion.cargarMiniaturaPublicacion
import kotlinx.coroutines.launch

class BitacoraViewModel : ViewModel() {
    var uiState by mutableStateOf(BitacoraUiState())
        private set

    fun actualizarAnotacion(texto: String) {
        uiState = uiState.copy(anotacion = texto)
    }

    fun seleccionarImagen(resolver: ContentResolver, uri: Uri) {
        viewModelScope.launch {
            try {
                val miniatura = cargarMiniaturaPublicacion(resolver, uri)
                uiState = uiState.copy(imagenUri = uri, imagenVistaPrevia = miniatura)
            } catch (_: Exception) {
            }
        }
    }

    fun quitarImagen() {
        uiState = uiState.copy(imagenUri = null, imagenVistaPrevia = null)
    }
}

