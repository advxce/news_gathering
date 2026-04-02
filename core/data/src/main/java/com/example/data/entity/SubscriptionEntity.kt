package com.example.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "subscription",
)
data class SubscriptionEntity(
    @PrimaryKey
    val id: Long,
    val userId: Long,
    val categoryId: Long?,
    val sourceId: Long?,
)
