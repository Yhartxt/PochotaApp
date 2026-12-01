package com.yharim.pochota.features.comunidad.data.dto

import com.google.gson.annotations.SerializedName
import com.yharim.pochota.core.network.PaginacionDto

data class AutorDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("nombre_usuario") val nombreUsuario: String?,
    @SerializedName("foto_perfil") val fotoPerfil: String?
)

data class PublicacionDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("usuario") val usuario: AutorDto?,
    @SerializedName("contenido") val contenido: String?,
    @SerializedName("foto_publicacion") val fotoPublicacion: String?,
    @SerializedName("total_comentarios") val totalComentarios: Int?,
    @SerializedName("fecha_publicacion") val fechaPublicacion: String?
)

data class PublicacionesResponseDto(
    @SerializedName("status") val status: String?,
    @SerializedName("pagination") val pagination: PaginacionDto?,
    @SerializedName("data") val data: List<PublicacionDto>?
)

data class ComentarioDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("id_publicacion") val idPublicacion: Int?,
    @SerializedName("id_usuario") val idUsuario: Int?,
    @SerializedName("usuario") val usuario: AutorDto?,
    @SerializedName("comentario") val comentario: String?,
    @SerializedName("fecha_comentario") val fechaComentario: String?
)

data class PublicacionRequestDto(
    @SerializedName("contenido") val contenido: String,
    @SerializedName("foto_publicacion") val fotoPublicacion: String? = null
)

data class ComentarioRequestDto(
    @SerializedName("comentario") val comentario: String
)

/** Respuesta mínima al crear: solo nos interesa que sea exitosa. */
data class IdDto(
    @SerializedName("id") val id: Int?
)
