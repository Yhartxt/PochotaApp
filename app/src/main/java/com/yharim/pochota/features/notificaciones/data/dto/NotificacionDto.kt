package com.yharim.pochota.features.notificaciones.data.dto

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName

data class NotificacionDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("comentario_id") val comentarioId: Int?,
    @SerializedName("publicacion_id") val publicacionId: Int?,
    @SerializedName("autor_comentario") val autorComentario: JsonElement?,
    @SerializedName("mensaje") val mensaje: String?,
    @SerializedName("leida") val leida: Boolean?,
    @SerializedName("fecha_notificacion") val fechaNotificacion: String?
)
