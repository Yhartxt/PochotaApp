package com.yharim.pochota.core.session

/** Lo que guarde datos del usuario en memoria implementa esto para borrarlos al cerrar sesión. */
interface LimpiableAlCerrarSesion {
    fun limpiarAlCerrarSesion()
}
