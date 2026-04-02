package com.example.network.api

import com.example.network.dto.category.CategoryDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface CategoryApi {

    @GET("category")
    suspend fun getAllCategories(): Response<List<CategoryDTO>>

    @POST("category")
    suspend fun createCategory(@Body categoryDTO: CategoryDTO): Response<CategoryDTO>

    @GET("category/{categoryId}")
    suspend fun getCategoryById(@Path("categoryId") categoryId: Long): Response<CategoryDTO>

    @DELETE("category/{categoryId}")
    suspend fun deleteCategoryById(@Path("categoryId") categoryId: Long)

    @GET("category/{categoryName}")
    suspend fun getCategoryByName(@Path("categoryName") categoryName:String): Response<CategoryDTO>

}