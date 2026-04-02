package com.example.network.api

import com.example.network.dto.news.NewsDTO
import com.example.network.dto.news.NewsPageDTO
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface NewsApi {

    @GET("news")
    suspend fun getAllNews(
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20,
        @Query("sortBy") sortBy: String = "publishedAt",
        @Query("sortDirection") sortDirection: String = "DESC"
    ): Response<NewsPageDTO>

    @GET("news/category/{name}")
    suspend fun getNewsByCategory(
        @Path("name") name: String,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): Response<NewsPageDTO>

    @GET("news/search")
    suspend fun searchNews(
        @Query("q") query: String,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): Response<NewsPageDTO>

    @POST("news")
    suspend fun createNews(@Body newsDTO: NewsDTO): Response<NewsDTO>

    @POST("news/fetch")
    suspend fun fetchNews(): Response<ResponseBody>

    @POST("news/fetch/{category}")
    suspend fun fetchNewsByCategory(@Path("category") category: String): Response<ResponseBody>
}