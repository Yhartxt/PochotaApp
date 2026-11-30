package com.yharim.pochota.core.network

suspend fun <T> safeApiCall(apiCall: suspend () -> T): ApiResult<T> {
    return try {
        ApiResult.Success(apiCall())
    } catch (e: Exception) {
        ApiResult.Error(e.localizedMessage ?: "Error desconocido")
    }
}
