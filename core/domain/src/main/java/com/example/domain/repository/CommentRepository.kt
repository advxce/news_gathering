package com.example.domain.repository

import com.example.domain.model.Comment

interface CommentRepository {

    suspend fun getCommentsByUser(userId: Long): List<Comment>

    suspend fun getCommentsByNews(newsId: Long): List<Comment>

    suspend fun createComment(userId: Long, newsId: Long, content: String): Comment

}