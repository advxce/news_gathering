package com.example.domain.model

data class Comment(
    val id: Long,
    val newsId: Long,
    val userId: Long,
    val text: String,
    val createdAt: String
)
