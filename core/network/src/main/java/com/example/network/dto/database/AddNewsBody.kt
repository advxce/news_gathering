package com.example.network.dto.database

import kotlinx.serialization.Serializable

@Serializable
data class AddNewsBody(
    val title: String,
    val content: String,
    val sourceId: Long,
    val categoryId:Long,
    val authorId:Long,
)
