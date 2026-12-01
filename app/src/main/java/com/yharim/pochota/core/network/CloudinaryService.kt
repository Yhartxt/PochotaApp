package com.yharim.pochota.core.network

import android.content.ContentResolver
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.ByteArrayOutputStream

suspend fun subirImagenACloudinary(
    resolver: ContentResolver,
    uri: Uri,
    client: OkHttpClient = OkHttpClient()
): String? = withContext(Dispatchers.IO) {
    try {
        val ladoMaximo = 1024
        val bitmap = if (Build.VERSION.SDK_INT >= 28) {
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
            val opciones = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opciones) }
            opciones.inSampleSize = 1
            while (maxOf(opciones.outWidth, opciones.outHeight) / opciones.inSampleSize > ladoMaximo) {
                opciones.inSampleSize *= 2
            }
            opciones.inJustDecodeBounds = false
            resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opciones) } ?: return@withContext null
        }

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
            val responseBodyString = response.body?.string() ?: ""
            Log.d("Cloudinary", "Respuesta Cloudinary code=${response.code}, body=$responseBodyString")
            if (!response.isSuccessful) {
                Log.e("Cloudinary", "Error al subir (${response.code}): $responseBodyString")
                return@withContext null
            }
            val json = JSONObject(responseBodyString)
            val secureUrl = json.optString("secure_url")
            Log.d("Cloudinary", "secure_url obtenida: $secureUrl")
            return@withContext secureUrl.takeIf { it.isNotBlank() }
        }
    } catch (e: Exception) {
        Log.e("Cloudinary", "Excepción al subir imagen", e)
        null
    }
}
