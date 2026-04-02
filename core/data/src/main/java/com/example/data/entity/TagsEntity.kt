package com.example.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tags")
data class TagsEntity(
    @PrimaryKey
    val id: Long,
    val name: String
)
