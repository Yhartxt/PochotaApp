package com.yharim.pochota.push

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object NotificationChannels {
    const val CANAL_PRINCIPAL_ID = "pochota_canal_principal"

    fun crearCanales(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val canal = NotificationChannel(
                CANAL_PRINCIPAL_ID,
                "Notificaciones de Pochota",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Canal principal para alertas y avisos de la comunidad"
            }
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(canal)
        }
    }
}
