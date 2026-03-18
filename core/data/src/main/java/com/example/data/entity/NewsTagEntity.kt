package com.example.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "news-tag",
)
data class NewsTagEntity(
    @PrimaryKey
    val id:Long,
    val newsId:Long,
    val tagId:Long
)
