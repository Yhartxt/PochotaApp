package com.yharim.pochota.ui.Screen.bitacora

import android.net.Uri
import androidx.compose.ui.graphics.ImageBitmap

/** Borrador en memoria del formulario; no es un DTO ni una anotación ya guardada. */
data class BitacoraUiState(
    val anotacion: String = "",
    val imagenUri: Uri? = null,
    val imagenVistaPrevia: ImageBitmap? = null,
    val estaPreparandoImagen: Boolean = false,
    val estaGuardando: Boolean = false,
    val mensajeError: String? = null,
    val guardadoExitoso: Boolean = false
)


// TODO(API): al integrar CU-13 / RF-22, la anotación debe referenciar una planta real.
// Recibir su identificador desde la navegación o el flujo de selección aprobado.
// El diseño actual no define ese selector ni la acción de guardar: no inventarlos aquí.
// Las imágenes requieren acordar su representación con la API; no añadir campos a la BD
// ni asumir que un URI local del teléfono es una URL accesible desde el servidor.
