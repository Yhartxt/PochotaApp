package com.yharim.pochota.core.network

import com.google.gson.annotations.SerializedName

data class ApiResponseDto<T>(
    @SerializedName("status") val status: String?,
    @SerializedName("message") val message: String?,
    @SerializedName("data") val data: T?
)