package com.yharim.pochota.core.storage

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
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

    val token: Flow<String?> = dataStore.data.map { it[tokenKey] }

    suspend fun guardar(token: String) {
        dataStore.edit { it[tokenKey] = token }
    }

    suspend fun limpiar() {
        dataStore.edit { it.remove(tokenKey) }
    }
}