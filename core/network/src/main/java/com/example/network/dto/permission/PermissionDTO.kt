package com.example.network.dto.permission

import kotlinx.serialization.Serializable

@Serializable
data class PermissionDTO(
    val id:Long? = null,
    val code:String,
    val description:String? = null,
)
