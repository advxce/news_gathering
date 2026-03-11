package com.example.network.api

import com.example.network.dto.news.NewsDTO
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface NewsApi {

    @GET("news")
    suspend fun getAllNews(): Response<List<NewsDTO>>

    @GET("news/category/{name}")
    suspend fun getNewsByCategory(@Path("name") name: String): Response<List<NewsDTO>>

    @POST("news")
    suspend fun createNews(@Body newsDTO: NewsDTO): Response<NewsDTO>

    @POST("news/fetch")
    suspend fun fetchNews(): ResponseBody

    @POST("news/fetch/{category}")
    suspend fun fetchNewsByCategory(@Path("category") category: String): ResponseBody
}