package com.example.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "comments",
)
data class CommentsEntity(
    @PrimaryKey
    val id: Long,
    val newsId: Long,
    val userId: Long,
    val text: String,
    val createdAt: String
)
