package com.yharim.pochota.features.auth.data

import com.yharim.pochota.core.network.ApiResponseDto
import com.yharim.pochota.features.auth.data.dto.LoginDataDto
import com.yharim.pochota.features.auth.data.dto.LoginRequestDto
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): ApiResponseDto<LoginDataDto>
}