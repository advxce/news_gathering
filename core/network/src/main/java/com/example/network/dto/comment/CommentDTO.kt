package com.example.network.dto.comment

import kotlinx.serialization.Serializable
import java.time.LocalDateTime

@Serializable
data class CommentDTO(
    val id: Long,
    val newsId: Long,
    val userId: Long,
    val text: String,
    val createdAt: String
)
