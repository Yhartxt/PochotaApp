package com.yharim.pochota.core.navigation

object Rutas {
    const val AUTH = "auth"
    const val INICIO = "inicio"
    const val BITACORA = "bitacora"
    const val ENCICLOPEDIA = "enciclopedia"
    const val FAVORITOS = "favoritos"
    const val COMUNIDAD = "comunidad"
    const val NOTIFICACIONES = "notificaciones"
    const val PERFIL = "perfil"

    const val ARG_PLANTA_ID = "plantaId"
    const val DETALLE_PLANTA = "planta/{$ARG_PLANTA_ID}"

    const val ARG_PUBLICACION_ID = "publicacionId"
    const val DETALLE_PUBLICACION = "publicacion/{$ARG_PUBLICACION_ID}"
    const val CREAR_PUBLICACION = "crear-publicacion"

    fun detallePlanta(plantaId: Int) = "planta/$plantaId"
    fun detallePublicacion(publicacionId: Int) = "publicacion/$publicacionId"

}
