package com.yharim.pochota.push

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.yharim.pochota.MainActivity
import com.yharim.pochota.R
import com.yharim.pochota.core.storage.TokenStore
import com.yharim.pochota.features.notificaciones.domain.NotificacionesRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PochotaMessagingService : FirebaseMessagingService() {

    @Inject
    lateinit var notificacionesRepository: NotificacionesRepository

    @Inject
    lateinit var tokenStore: TokenStore

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        CoroutineScope(Dispatchers.IO).launch {
            val sessionToken = tokenStore.token.first()
            if (!sessionToken.isNullOrBlank()) {
                notificacionesRepository.registrarFcmToken(token)
            }
        }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        Log.d("PochotaFCM", "Mensaje recibido de: ${message.from}")
        Log.d("PochotaFCM", "Payload de datos: ${message.data}")

        val titulo = message.notification?.title ?: message.data["title"] ?: "Pochota"
        val cuerpo = message.notification?.body ?: message.data["body"] ?: "Tienes una nueva notificación"

        mostrarNotificacion(titulo, cuerpo)
    }

    private fun mostrarNotificacion(titulo: String, cuerpo: String) {
        NotificationChannels.crearCanales(this)

        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        val notificacion = NotificationCompat.Builder(this, NotificationChannels.CANAL_PRINCIPAL_ID)
            .setSmallIcon(R.drawable.icono_notificaciones)
            .setContentTitle(titulo)
            .setContentText(cuerpo)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        notificationManager.notify(System.currentTimeMillis().toInt(), notificacion)
    }
}
