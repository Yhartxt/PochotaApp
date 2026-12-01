package com.yharim.pochota.features.comunidad.ui

import com.yharim.pochota.core.util.formatearFechaServidor
import com.yharim.pochota.features.comunidad.domain.AutorPublicacion
import com.yharim.pochota.features.comunidad.domain.Comentario
import com.yharim.pochota.features.comunidad.domain.Publicacion
import com.yharim.pochota.ui.Screen.enredadera.AutorPublicacionUiState
import com.yharim.pochota.ui.Screen.enredadera.PublicacionUiState
import com.yharim.pochota.ui.Screen.publicaciones.ComentarioUiState

fun AutorPublicacion.toUi() = AutorPublicacionUiState(
    id = id,
    nombreUsuario = nombreUsuario,
    fotoUrl = fotoPerfil
)

fun Publicacion.toUi() = PublicacionUiState(
    id = id,
    autor = autor.toUi(),
    contenido = contenido,
    fechaPublicacionTexto = formatearFechaServidor(fecha),
    imagenUrl = foto,
    totalComentarios = totalComentarios
)

fun Comentario.toUi() = ComentarioUiState(
    id = id,
    publicacionId = publicacionId,
    autor = autor.toUi(),
    texto = texto,
    fechaComentarioTexto = formatearFechaServidor(fecha)
)
