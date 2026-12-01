package com.yharim.pochota.features.comunidad.data.mapper

import com.yharim.pochota.features.comunidad.data.dto.AutorDto
import com.yharim.pochota.features.comunidad.data.dto.ComentarioDto
import com.yharim.pochota.features.comunidad.data.dto.PublicacionDto
import com.yharim.pochota.features.comunidad.domain.AutorPublicacion
import com.yharim.pochota.features.comunidad.domain.Comentario
import com.yharim.pochota.features.comunidad.domain.Publicacion

fun AutorDto.toDomain(): AutorPublicacion? {
    val idAutor = id ?: return null
    return AutorPublicacion(
        id = idAutor,
        nombreUsuario = nombreUsuario.orEmpty(),
        fotoPerfil = fotoPerfil?.takeIf { it.isNotBlank() }
    )
}

fun PublicacionDto.toDomain(): Publicacion? {
    val idPublicacion = id ?: return null
    val autor = usuario?.toDomain() ?: return null
    return Publicacion(
        id = idPublicacion,
        autor = autor,
        contenido = contenido.orEmpty(),
        foto = fotoPublicacion?.takeIf { it.isNotBlank() },
        totalComentarios = totalComentarios ?: 0,
        fecha = fechaPublicacion.orEmpty()
    )
}

fun ComentarioDto.toDomain(): Comentario? {
    val idComentario = id ?: return null
    val publicacionId = idPublicacion ?: return null
    val autor = usuario?.toDomain() ?: return null
    return Comentario(
        id = idComentario,
        publicacionId = publicacionId,
        autor = autor,
        texto = comentario.orEmpty(),
        fecha = fechaComentario.orEmpty()
    )
}
