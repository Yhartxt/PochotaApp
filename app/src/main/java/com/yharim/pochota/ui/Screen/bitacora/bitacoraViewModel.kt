package com.yharim.pochota.ui.Screen.bitacora

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BitacoraViewModel : ViewModel() {
    var uiState by mutableStateOf(BitacoraUiState())
        private set

    fun actualizarAnotacion(texto: String) {
        uiState = uiState.copy(anotacion = texto)
    }

    // TODO(API): recibir el Repository por constructor cuando exista la capa de datos.
    // El Repository realizará las solicitudes; la Screen solo enviará eventos.
    //
    // TODO(API): implementar el alta de una anotación (CU-13 / RF-22) cuando se conecte
    // la acción de guardar aprobada. Enviar el texto y la referencia de una planta real
    // según el DTO acordado. El propietario debe determinarse mediante la sesión JWT
    // verificada por la API, nunca mediante un identificador editable en el formulario.
    //
    // TODO(API): publicar los estados de carga, error y éxito según la respuesta real.
    // Conservar el borrador ante fallos y limpiarlo únicamente tras confirmar el guardado.
    // Escribir en el campo NO envía solicitudes ni guarda automáticamente.
    //
    // TODO(API): conectar las imágenes cuando se confirme el contrato de carga para bitácora.
    // La selección local y la subida al servidor son pasos distintos. No exponer secretos
    // ni inventar rutas, multipart, tablas o nombres de campos.
}
