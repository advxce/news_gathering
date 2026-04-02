package com.example.network.api

import com.example.network.dto.comment.CommentBody
import com.example.network.dto.comment.CommentDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface CommentApi {

    @GET("comments/{userId}")
    suspend fun getCommentByUserId(@Path("userId") userId: Long): Response<List<CommentDTO>>

    @POST("comments")
    suspend fun createComment(@Body commentBody: CommentBody): Response<CommentDTO>

}