package com.example.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "user",
    )
data class UserEntity(
    @PrimaryKey
    val id: Long? = null,
    val username: String,
    val email: String? = null,
    val roleId: Long? = null,
    val name: String,
    val token: String? = null,
    val isAuthenticated: Boolean = false,
    val lastLoginTime: Long = 0
)
