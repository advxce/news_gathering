package com.example.network.dto.newsTag

import kotlinx.serialization.Serializable

@Serializable
data class NewsTagDTO(
    val id:Long? = null,
    val newsId:Long,
    val tagId:Long
)
