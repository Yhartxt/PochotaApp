package com.yharim.pochota.features.notificaciones.domain

data class Notificacion(
    val id: Int,
    val comentarioId: Int,
    val publicacionId: Int,
    val autorComentario: String,
    val mensaje: String,
    val leida: Boolean,
    val fecha: String
)
