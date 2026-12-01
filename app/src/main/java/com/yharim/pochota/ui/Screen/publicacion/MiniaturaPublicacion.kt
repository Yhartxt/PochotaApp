package com.yharim.pochota.ui.Screen.publicacion

import android.content.ContentResolver
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import android.os.Build
import android.util.Base64
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import java.io.ByteArrayOutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Carga miniatura y comprimida/convierte a Base64 data URI para la API. */
internal suspend fun cargarMiniaturaPublicacion(
    resolver: ContentResolver,
    uri: Uri
): ImageBitmap = withContext(Dispatchers.IO) {
    val ladoMaximo = 1280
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
        require(opciones.outWidth > 0 && opciones.outHeight > 0)
        opciones.inSampleSize = 1
        while (maxOf(opciones.outWidth, opciones.outHeight) / opciones.inSampleSize > ladoMaximo) {
            opciones.inSampleSize *= 2
        }
        opciones.inJustDecodeBounds = false
        opciones.inPreferredConfig = Bitmap.Config.ARGB_8888
        val decodificada = resolver.openInputStream(uri)?.use {
            BitmapFactory.decodeStream(it, null, opciones)
        } ?: error("No se pudo leer la imagen")

        val orientacion = try {
            resolver.openInputStream(uri)?.use {
                ExifInterface(it).getAttributeInt(
                    ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL
                )
            } ?: ExifInterface.ORIENTATION_NORMAL
        } catch (_: Exception) {
            ExifInterface.ORIENTATION_NORMAL
        }
        val matriz = Matrix()
        when (orientacion) {
            ExifInterface.ORIENTATION_FLIP_HORIZONTAL -> matriz.setScale(-1f, 1f)
            ExifInterface.ORIENTATION_ROTATE_180 -> matriz.setRotate(180f)
            ExifInterface.ORIENTATION_FLIP_VERTICAL -> matriz.setScale(1f, -1f)
            ExifInterface.ORIENTATION_TRANSPOSE -> { matriz.setRotate(90f); matriz.postScale(-1f, 1f) }
            ExifInterface.ORIENTATION_ROTATE_90 -> matriz.setRotate(90f)
            ExifInterface.ORIENTATION_TRANSVERSE -> { matriz.setRotate(-90f); matriz.postScale(-1f, 1f) }
            ExifInterface.ORIENTATION_ROTATE_270 -> matriz.setRotate(-90f)
        }
        if (matriz.isIdentity) decodificada else {
            val orientada = Bitmap.createBitmap(
                decodificada, 0, 0, decodificada.width, decodificada.height, matriz, true
            )
            if (orientada !== decodificada) decodificada.recycle()
            orientada
        }
    }
    bitmap.asImageBitmap()
}

/** Convierte el Uri a una cadena Base64 con prefijo data URI para enviar a la API. */
internal suspend fun convertirUriABase64(
    resolver: ContentResolver,
    uri: Uri
): String = withContext(Dispatchers.IO) {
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
        resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opciones) } ?: error("Error leyendo imagen")
    }

    val outputStream = ByteArrayOutputStream()
    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
    val bytes = outputStream.toByteArray()
    val base64String = Base64.encodeToString(bytes, Base64.NO_WRAP)
    "data:image/jpeg;base64,$base64String"
}

