package com.example.news.model

data class NewsUi(
    val id: Long,
    val title: String,
    val content: String?,
    val publishedAt: String?,
    val sourceId: Long?,
    val categoryName: String,
    val authorId: Long?,
    val image: String?,
)
