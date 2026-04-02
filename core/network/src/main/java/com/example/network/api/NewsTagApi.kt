package com.example.network.api

import com.example.network.dto.newsTag.NewsTagDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface NewsTagApi {

    @GET("news-tags")
    suspend fun getAllNewsTags(): Response<List<NewsTagDTO>>

    @POST("news-tags")
    suspend fun createNewsTag(@Body newsTagDTO: NewsTagDTO): Response<NewsTagDTO>

    @DELETE("news-tags/{id}")
    suspend fun deleteNewsTagById(@Path("id") id: Long)

}