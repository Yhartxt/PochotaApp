package com.yharim.pochota.features.notificaciones.ui

import com.yharim.pochota.core.util.formatearFechaRelativa
import com.yharim.pochota.features.notificaciones.domain.Notificacion
import com.yharim.pochota.ui.Screen.notifiaciones.NotificacionUiState

fun Notificacion.toUi() = NotificacionUiState(
    id = id,
    comentarioId = comentarioId,
    publicacionId = publicacionId,
    autorComentario = autorComentario,
    mensaje = mensaje,
    fechaTexto = formatearFechaRelativa(fecha),
    leida = leida
)

