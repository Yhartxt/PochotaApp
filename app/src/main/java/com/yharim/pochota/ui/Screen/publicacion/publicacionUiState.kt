package com.yharim.pochota.ui.Screen.publicacion

import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.ImageBitmap
import com.yharim.pochota.ui.Screen.enredadera.AutorPublicacionUiState

/** Borrador en memoria. La identidad se recibe de la sesión, nunca del formulario. */
data class CrearPublicacionUiState(
    val autor: AutorPublicacionUiState? = null,
    val contenido: String = "",
    val imagenUri: Uri? = null,
    val imagenVistaPrevia: ImageBitmap? = null,
    @param:DrawableRes val imagenLocal: Int? = null,
    val estaPreparandoImagen: Boolean = false,
    val estaPublicando: Boolean = false,
    val errorContenido: String? = null,
    val errorImagen: String? = null,
    val mensajeError: String? = null,
    val publicada: Boolean = false
) {
    val puedePublicar: Boolean
        get() = contenido.isNotBlank() && !estaPreparandoImagen && !estaPublicando
}

// TODO(API): POST /api/v1/publicaciones (§5.2): contenido obligatorio no vacío;
// titulo opcional (se omite en este diseño); foto_publicacion opcional, UNA imagen.
// El autor real lo determina el servidor mediante JWT. No enviar usuario_id,
// nombreUsuario, fecha ni IDs ficticios de los previews en la solicitud.
// imagenLocal solo pertenece a ejemplos; imagenUri apunta a la selección real.
// La miniatura es solo presentación: preparar el archivo para Base64 fuera del hilo
// principal, según el tamaño/MIME admitidos por la API (límite de bytes por confirmar).
// No enviar la URI content:// como si fuera foto_publicacion ni leer el archivo en Compose.
