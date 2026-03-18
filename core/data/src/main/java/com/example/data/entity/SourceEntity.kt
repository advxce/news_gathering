package com.example.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sources")
data class SourceEntity(
    @PrimaryKey
    val id: Long,
    val name: String,
    val baseUrl: String?,
    val rssUrl: String?,
    val active: Boolean = true
)
