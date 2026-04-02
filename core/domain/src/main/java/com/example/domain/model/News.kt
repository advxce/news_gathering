package com.example.domain.model

data class News(
    val id: Long,
    val title: String,
    val content: String?,
    val publishedAt: String?,
    val sourceId: Long?,
    val categoryId: Long?,
    val authorId: Long?,
    val image: String?,
)
