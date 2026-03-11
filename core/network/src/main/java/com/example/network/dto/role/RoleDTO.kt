package com.example.network.dto.role

import kotlinx.serialization.Serializable

@Serializable
data class RoleDTO(
    val id: Long? = null,
    val name: String,
    val description: String? = null
)
