package com.yharim.pochota.features.notificaciones.data.mapper

import com.yharim.pochota.features.notificaciones.data.dto.NotificacionDto
import com.yharim.pochota.features.notificaciones.domain.Notificacion

fun NotificacionDto.toDomain(): Notificacion? {
    val idNotificacion = id ?: return null
    val autor = autorComentario?.takeIf { it.isNotBlank() } ?: "Alguien"
    return Notificacion(
        id = idNotificacion,
        comentarioId = comentarioId ?: 0,
        publicacionId = publicacionId ?: 0,
        autorComentario = autor,
        mensaje = mensaje?.takeIf { it.isNotBlank() } ?: "$autor comentó tu publicación",
        leida = leida ?: false,
        fecha = fechaNotificacion.orEmpty()
    )
}
