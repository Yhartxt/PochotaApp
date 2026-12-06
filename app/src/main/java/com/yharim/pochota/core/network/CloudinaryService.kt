package com.yharim.pochota.core.network

import android.content.ContentResolver
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.util.Log
import java.io.ByteArrayOutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

suspend fun subirImagenACloudinary(
    resolver: ContentResolver,
    uri: Uri,
    client: OkHttpClient = OkHttpClient()
): Result<String> = withContext(Dispatchers.IO) {
    try {
        val bitmap = decodificarBitmap(resolver, uri)
            ?: return@withContext Result.failure(Exception("No se pudo leer la imagen del dispositivo."))

        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 85, outputStream)
        val bytes = outputStream.toByteArray()

        val requestBody = MultipartBody.Builder()
            .setType(MultipartBody.FORM)
            .addFormDataPart("upload_preset", CloudinaryConfig.UPLOAD_PRESET)
            .addFormDataPart(
                "file",
                "upload.jpg",
                bytes.toRequestBody("image/jpeg".toMediaTypeOrNull(), 0, bytes.size)
            )
            .build()

        val request = Request.Builder()
            .url(CloudinaryConfig.URL_SUBIDA)
            .post(requestBody)
            .build()

        client.newCall(request).execute().use { response ->
            val responseBodyString = response.body?.string().orEmpty()
            Log.d("Cloudinary", "Respuesta Cloudinary code=${response.code}, body=$responseBodyString")

            if (!response.isSuccessful) {
                val mensajeErrorCloudinary = try {
                    JSONObject(responseBodyString).optJSONObject("error")?.optString("message")
                } catch (e: Exception) {
                    null
                } ?: "Error al subir a Cloudinary (${response.code})"

                val exDetallada = if (mensajeErrorCloudinary.contains("Unknown API key", ignoreCase = true)) {
                    "Error de Cloudinary: El Upload Preset ('${CloudinaryConfig.UPLOAD_PRESET}') debe configurarse como 'Unsigned' en el panel de Cloudinary."
                } else {
                    "Error de Cloudinary: $mensajeErrorCloudinary"
                }

                Log.e("Cloudinary", exDetallada)
                return@withContext Result.failure(Exception(exDetallada))
            }

            val json = JSONObject(responseBodyString)
            val secureUrl = json.optString("secure_url")
            if (secureUrl.isNotBlank()) {
                Result.success(secureUrl)
            } else {
                Result.failure(Exception("Cloudinary no devolvió una URL válida de la imagen."))
            }
        }
    } catch (e: Exception) {
        Log.e("Cloudinary", "Excepción al subir imagen", e)
        Result.failure(Exception("Fallo al subir imagen: ${e.localizedMessage}"))
    }
}

private fun decodificarBitmap(resolver: ContentResolver, uri: Uri): Bitmap? {
    val ladoMaximo = 1024
    return try {
        if (Build.VERSION.SDK_INT >= 28) {
            val fuente = ImageDecoder.createSource(resolver, uri)
            ImageDecoder.decodeBitmap(fuente) { decoder, info, _ ->
                val proporcion = minOf(1f, ladoMaximo.toFloat() / maxOf(info.size.width, info.size.height))
                decoder.setTargetSize(
                    (info.size.width * proporcion).toInt().coerceAtLeast(1),
                    (info.size.height * proporcion).toInt().coerceAtLeast(1)
                )
                decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
            }
        } else {
            decodificarBitmapLegacy(resolver, uri, ladoMaximo)
        }
    } catch (e: Exception) {
        decodificarBitmapLegacy(resolver, uri, ladoMaximo)
    }
}

private fun decodificarBitmapLegacy(resolver: ContentResolver, uri: Uri, ladoMaximo: Int): Bitmap? {
    return try {
        val opciones = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opciones) }
        opciones.inSampleSize = 1
        while (maxOf(opciones.outWidth, opciones.outHeight) / opciones.inSampleSize > ladoMaximo) {
            opciones.inSampleSize *= 2
        }
        opciones.inJustDecodeBounds = false
        resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opciones) }
    } catch (e: Exception) {
        null
    }
}
