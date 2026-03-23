package com.example.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "uploads",
)
data class UploadEntity(
    @PrimaryKey
    val id: Long? = null,
    val newsId: Long? = null,
    val filePath: String,
    val fileType: String? = null,
)
