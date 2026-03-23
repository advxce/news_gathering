package com.example.network.dto.news

import kotlinx.serialization.Serializable

@Serializable
data class NewsDTO(
    val id: Long? = null,
    val title: String,
    val content: String? = null,
    val publishedAt: String? = null,
    val sourceId: Long? = null,
    val categoryId: Long? = null,
    val authorId: Long? = null,
    val image: String? = null,
)
