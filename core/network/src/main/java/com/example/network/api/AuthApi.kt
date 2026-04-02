package com.example.network.api

import com.example.network.dto.auth.LoginBody
import com.example.network.dto.auth.RegisterBody
import com.example.network.dto.auth.ResponseLoginBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/login")
    suspend fun login(@Body loginBody: LoginBody): Response<ResponseLoginBody>

    @POST("auth/register")
    suspend fun register(@Body registerBody: RegisterBody): ResponseBody

}