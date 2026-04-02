package com.example.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "logs",
)
data class LogsEntity(
    @PrimaryKey
    val id: Long,
    val userId: Long,
    val action: String,
    val entityType: String?,
    val entityId: Long?,
)
