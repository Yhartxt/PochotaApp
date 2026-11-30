package com.yharim.pochota.core.network

import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException
import retrofit2.HttpException

private data class ErrorBodyDto(
    @SerializedName("message") val message: String?
)

suspend fun <T> safeApiCall(apiCall: suspend () -> T): ApiResult<T> {
    return try {
        ApiResult.Success(apiCall())
    } catch (e: CancellationException) {
        throw e
    } catch (e: HttpException) {
        val mensaje = leerMensajeDelServidor(e) ?: mensajeParaCodigo(e.code())
        ApiResult.Error(mensaje, e.code())
    } catch (e: IOException) {
        ApiResult.Error("Sin conexión. Revisa tu internet e inténtalo de nuevo.")
    } catch (e: Exception) {
        ApiResult.Error(e.localizedMessage ?: "Error desconocido")
    }
}

private fun leerMensajeDelServidor(e: HttpException): String? =
    try {
        val cuerpo = e.response()?.errorBody()?.string()
        Gson().fromJson(cuerpo, ErrorBodyDto::class.java)?.message
    } catch (ignorada: Exception) {
        null
    }

private fun mensajeParaCodigo(codigo: Int): String = when (codigo) {
    400 -> "Solicitud incorrecta"
    401 -> "No autorizado"
    403 -> "Prohibido"
    404 -> "No encontrado"
    409 -> "Ese registro ya existe"
    in 500..599 -> "Error interno del servidor"
    else -> "Error de red ($codigo)"
}