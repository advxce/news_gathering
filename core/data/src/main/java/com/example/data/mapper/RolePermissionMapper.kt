package com.example.data.mapper

import com.example.data.entity.PermissionEntity
import com.example.data.entity.RoleEntity
import com.example.data.entity.RolePermissionsEntity
import com.example.network.dto.permission.PermissionDTO
import com.example.network.dto.role.RoleDTO
import com.example.network.dto.rolePermission.RolePermissionDTO

fun PermissionDTO.toEntity(): PermissionEntity {
    return PermissionEntity(
        id = id?: -1,
        code = code,
        description = description
    )
}

fun PermissionEntity.toDTO(): PermissionDTO {
    return PermissionDTO(
        id = id,
        code = code,
        description = description
    )
}

// RoleMapper
fun RoleDTO.toEntity(): RoleEntity {
    return RoleEntity(
        id = id?: -1,
        name = name,
        description = description ?: "none"
    )
}

fun RoleEntity.toDTO(): RoleDTO {
    return RoleDTO(
        id = id,
        name = name,
        description = description
    )
}

// RolePermissionMapper
fun RolePermissionDTO.toEntity(): RolePermissionsEntity {
    return RolePermissionsEntity(
        roleId = roleId,
        permissionId = permissionId,
        id = id?: -1
    )
}

fun RolePermissionsEntity.toDTO(): RolePermissionDTO {
    return RolePermissionDTO(
        id = id,
        roleId = roleId,
        permissionId = permissionId
    )
}