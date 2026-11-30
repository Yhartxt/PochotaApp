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

    fun detallePlanta(plantaId: Int) = "planta/$plantaId"
}
