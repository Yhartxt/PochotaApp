package com.yharim.pochota.features.notificaciones.data.mapper

import com.yharim.pochota.features.notificaciones.data.dto.NotificacionDto
import com.yharim.pochota.features.notificaciones.domain.Notificacion

fun NotificacionDto.toDomain(): Notificacion? {
    val idNotificacion = id ?: return null

    val autorStr = when {
        autorComentario == null || autorComentario.isJsonNull -> null
        autorComentario.isJsonPrimitive -> autorComentario.asString
        autorComentario.isJsonObject -> {
            val obj = autorComentario.asJsonObject
            when {
                obj.has("nombre_usuario") && !obj.get("nombre_usuario").isJsonNull -> obj.get("nombre_usuario").asString
                obj.has("nombre") && !obj.get("nombre").isJsonNull -> obj.get("nombre").asString
                obj.has("username") && !obj.get("username").isJsonNull -> obj.get("username").asString
                else -> null
            }
        }
        else -> null
    }

    val autor = autorStr?.takeIf { it.isNotBlank() } ?: "Alguien"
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
