package com.yharim.pochota.features.auth.data.dto

data class LoginRequest(val correo: String, val contrasena: String)
data class RegistroRequest(val usuario: String, val correo: String, val contrasena: String)
data class AuthResponse(val token: String, val mensaje: String)
