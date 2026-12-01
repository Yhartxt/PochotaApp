package com.yharim.pochota.core.network

import com.google.gson.annotations.SerializedName

data class PaginacionDto(
    @SerializedName("page") val page: Int?,
    @SerializedName("limit") val limit: Int?,
    @SerializedName("total") val total: Int?
)
