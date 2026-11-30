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

    val token: Flow<String?> = dataStore.data.map { it[tokenKey] }
    val usuarioId: Flow<Int?> = dataStore.data.map { it[usuarioIdKey] }

    suspend fun guardarSesion(token: String, usuarioId: Int) {
        dataStore.edit {
            it[tokenKey] = token
            it[usuarioIdKey] = usuarioId
        }
    }

    suspend fun limpiar() {
        dataStore.edit { it.clear() }
    }
}