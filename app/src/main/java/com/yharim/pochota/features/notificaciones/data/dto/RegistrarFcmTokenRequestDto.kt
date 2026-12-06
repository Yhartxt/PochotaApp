package com.yharim.pochota.features.notificaciones.data.dto

import com.google.gson.annotations.SerializedName

data class RegistrarFcmTokenRequestDto(
    @SerializedName("token_fcm")
    val tokenFcm: String
)
