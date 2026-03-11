package com.example.network.dto.rolePermission

import kotlinx.serialization.Serializable

@Serializable
data class RolePermissionDTO(
    val id:Long? = null,
    val roleId:Long,
    val permissionId:Long,
)
