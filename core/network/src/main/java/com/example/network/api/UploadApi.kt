package com.example.network.api

import com.example.network.dto.upload.UploadDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface UploadApi {

    @GET("uploads")
    suspend fun getAllUploads(): Response<List<UploadDTO>>

    @GET("uploads/{id}")
    suspend fun getUploadById(@Path("id") id: Long): Response<UploadDTO>

    @POST("uploads")
    suspend fun createUpload(@Body uploadDTO:UploadDTO): Response<UploadDTO>

    @DELETE("uploads/{id}")
    suspend fun deleteUploadById(@Path("id") id: Long)
}