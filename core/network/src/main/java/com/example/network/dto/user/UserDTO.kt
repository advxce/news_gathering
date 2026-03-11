package com.example.network.dto.user

import kotlinx.serialization.Serializable

@Serializable
data class UserDTO (
    val id: Long? = null,
    val username: String,
    val email: String? = null,
    val roleId: Long? = null,
    val name: String,
)