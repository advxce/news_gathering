package com.example.network.dto.comment

import kotlinx.serialization.Serializable

@Serializable
data class CommentBody(
    val newsId:Long,
    val userId:Long,
    val text:String
)
