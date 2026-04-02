package com.example.auth.model

data class UserUi(
    val id: Long,
    val username: String,
    val email: String,
    val role: String,
    val displayName: String,
    val isAdmin: Boolean = role == "ADMIN"
)
