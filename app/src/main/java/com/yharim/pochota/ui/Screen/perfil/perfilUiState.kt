package com.yharim.pochota.ui.Screen.perfil

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.ImageBitmap

const val MAX_CARACTERES_BIOGRAFIA = 250

data class PerfilUsuarioUiState(
    val id: Int,
    val nombreUsuario: String,
    val biografia: String = "",
    val fotoDecodificada: ImageBitmap? = null,
    @param:DrawableRes val fotoLocal: Int? = null,
    val fotoUrl: String? = null
)

data class PerfilUiState(
    val perfil: PerfilUsuarioUiState? = null,
    val biografia: String = "",
    val estaCargando: Boolean = false,
    val estaGuardando: Boolean = false,
    val errorCarga: String? = null,
    val errorBiografia: String? = null,
    val errorGuardado: String? = null,
    val cambiosGuardados: Boolean = false
) {
    val longitudBiografia: Int get() = biografia.codePointCount(0, biografia.length)
    val hayCambios: Boolean get() = perfil != null && biografia != perfil.biografia
    val puedeGuardar: Boolean
        get() = hayCambios && longitudBiografia <= MAX_CARACTERES_BIOGRAFIA &&
            !estaCargando && !estaGuardando
}

// TODO(API): GET /api/v1/usuarios/:id (§2.1). :id es usuario_id de la sesión
// autenticada, nunca un autor pulsado en Enredadera ni un ID escrito por el usuario.
// Mapear data.id, nombre_usuario, biografia y foto_perfil. No exponer credenciales.
// Decodificar foto_perfil Base64 fuera del hilo principal; fotoLocal es solo preview.
//
// TODO(API): PATCH /api/v1/usuarios/:id (§2.2), únicamente { biografia }.
// La instrucción actual autoriza SOLO editar biografía. No enviar nombre_usuario,
// foto_perfil ni el objeto de perfil completo, aunque el backend los admita.
// Máximo 250 caracteres. El contrato no exige texto no vacío: permitir borrar la bio.
// El servidor debe verificar JWT y propiedad; la comprobación local no lo sustituye.
