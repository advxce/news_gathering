package com.example.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "permission")
data class PermissionEntity(
    @PrimaryKey
    val id:Long,
    val code:String,
    val description:String? = null,
)
