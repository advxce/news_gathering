package com.example.news_gathering


import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {

    @POST("auth/login")
    suspend fun login(@Body loginBody: LoginBody): AuthResponse

    @POST("auth/register")
    suspend fun register(@Body registerBody: RegisterBody): ResponseBody

}