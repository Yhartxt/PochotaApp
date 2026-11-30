package com.yharim.pochota.core.navigation

sealed interface Rutas {
    data object Login : Rutas
    data object Registro : Rutas
    data object Inicio : Rutas
    data object Enciclopedia : Rutas
    data object Favoritos : Rutas
    data object Comunidad : Rutas
    data object Bitacora : Rutas
    data object Perfil : Rutas
    data object Notificaciones : Rutas
}
