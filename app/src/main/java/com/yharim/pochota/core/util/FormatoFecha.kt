package com.yharim.pochota.core.util

import java.time.Duration
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

/** Convierte "2026-11-30T18:20:00.123Z" a la zona horaria e idioma del teléfono. */
fun formatearFechaServidor(iso: String?): String {
    if (iso.isNullOrBlank()) return ""
    return try {
        DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT)
            .withLocale(Locale.getDefault())
            .withZone(ZoneId.systemDefault())
            .format(Instant.parse(iso))
    } catch (e: Exception) {
        ""
    }
}

/** "Hace un momento", "Hace 5 min", "Hace 3 h", "Ayer", o la fecha completa si es más antigua. */
fun formatearFechaRelativa(iso: String?, ahora: Instant = Instant.now()): String {
    if (iso.isNullOrBlank()) return ""
    return try {
        val minutos = Duration.between(Instant.parse(iso), ahora).toMinutes()
        when {
            minutos < 1 -> "Hace un momento"
            minutos < 60 -> "Hace $minutos min"
            minutos < 24 * 60 -> "Hace ${minutos / 60} h"
            minutos < 48 * 60 -> "Ayer"
            else -> formatearFechaServidor(iso)
        }
    } catch (e: Exception) {
        ""
    }
}

