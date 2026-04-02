package com.example.network.api

import com.example.network.dto.source.SourceDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface SourceApi {

    @GET("sources")
    suspend fun getAllSources(): Response<List<SourceDTO>>

    @POST("sources")
    suspend fun createSource(@Body sourceDTO:SourceDTO): Response<SourceDTO>

    @GET("sources/{sourceId}")
    suspend fun getSourceById(@Path("sourceId") sourceId: Long): Response<SourceDTO>

    @GET("sources/{sourceName}")
    suspend fun getSourceByName(@Path("sourceName") sourceName:String): Response<SourceDTO>

    @DELETE("sources/{sourceId}")
    suspend fun deleteSourceById(@Path("sourceId") sourceId: Long)

}