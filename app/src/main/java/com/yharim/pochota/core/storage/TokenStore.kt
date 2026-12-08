package com.yharim.pochota.core.storage

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Singleton
class TokenStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    private val tokenKey = stringPreferencesKey("jwt_token")
    private val usuarioIdKey = intPreferencesKey("usuario_id")
    private val correoKey = stringPreferencesKey("saved_correo")
    private val contrasenaKey = stringPreferencesKey("saved_contrasena")

    val token: Flow<String?> = dataStore.data.map { it[tokenKey] }
    val usuarioId: Flow<Int?> = dataStore.data.map { it[usuarioIdKey] }
    val correoGuardado: Flow<String?> = dataStore.data.map { it[correoKey] }
    val contrasenaGuardada: Flow<String?> = dataStore.data.map { it[contrasenaKey] }

    suspend fun guardarSesion(token: String, usuarioId: Int) {
        dataStore.edit {
            it[tokenKey] = token
            it[usuarioIdKey] = usuarioId
        }
    }

    suspend fun guardarCredenciales(correo: String, contrasena: String) {
        dataStore.edit {
            it[correoKey] = correo
            it[contrasenaKey] = contrasena
        }
    }

    suspend fun limpiar() {
        dataStore.edit {
            it.remove(tokenKey)
            it.remove(usuarioIdKey)
        }
    }
}
