package com.yharim.pochota.features.comunidad.domain

data class AutorPublicacion(
    val id: Int,
    val nombreUsuario: String,
    val fotoPerfil: String?
)

data class Publicacion(
    val id: Int,
    val autor: AutorPublicacion,
    val contenido: String,
    val foto: String?,
    val totalComentarios: Int,
    val fecha: String
)

data class Comentario(
    val id: Int,
    val publicacionId: Int,
    val autor: AutorPublicacion,
    val texto: String,
    val fecha: String
)

data class PaginaPublicaciones(
    val publicaciones: List<Publicacion>,
    val pagina: Int,
    val limite: Int,
    val total: Int
)
