package com.example.network.api

import com.example.network.dto.tag.TagDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface TagsApi {

    @GET("tags")
    suspend fun getAllTags(): Response<List<TagDTO>>

    @GET("tags/{id}")
    suspend fun getTagById(@Path("id") id: Long): Response<TagDTO>

    @POST("tags")
    suspend fun createTag(@Body tagDTO: TagDTO): Response<TagDTO>

    @DELETE("tags/{id}")
    suspend fun deleteTagById(@Path("id") id: Long)

}