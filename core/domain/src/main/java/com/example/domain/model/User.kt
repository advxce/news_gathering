package com.example.domain.model

data class User(
    val id: Long,
    val username: String,
    val email: String,
    val role: Role,
    val name: String? = null,
    val token: String? = null,
    val isAuthenticated: Boolean = false
)