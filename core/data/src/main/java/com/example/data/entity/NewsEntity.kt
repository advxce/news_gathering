package com.example.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "news",
)
data class NewsEntity(
    @PrimaryKey
    val id: Long,
    val title: String,
    val content: String?,
    val publishedAt: String?,
    val sourceId: Long?,
    val categoryId: Long?,
    val authorId: Long?,
    val image: String?,
)
