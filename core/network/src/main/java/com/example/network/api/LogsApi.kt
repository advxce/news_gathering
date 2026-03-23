package com.example.network.api

import com.example.network.dto.log.LogDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface LogsApi {

    @GET("logs")
    suspend fun getAllLogs(): Response<List<LogDTO>>

    @GET("logs/{id}")
    suspend fun getLogById(@Path("id") id: Long): Response<LogDTO>

    @POST("logs")
    suspend fun createLog(@Body log: LogDTO): Response<LogDTO>

    @DELETE("logs/{id}")
    suspend fun deleteLog(@Path("id") id: Long)

}