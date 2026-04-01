package com.example.network.dto.news

import kotlinx.serialization.Serializable

@Serializable
data class NewsPageDTO(
    val content: List<NewsDTO>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
    val totalPages: Int,
    val last: Boolean,
    val first: Boolean
)