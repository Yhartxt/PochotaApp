package com.yharim.pochota

import android.app.Application
import com.yharim.pochota.push.NotificationChannels
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class PochotaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationChannels.crearCanales(this)
    }
}
