package com.example.data.mapper

import com.example.data.entity.RolePermissionsEntity
import com.example.domain.model.RolePermission
import com.example.network.dto.rolePermission.RolePermissionDTO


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

fun RolePermission.toEntity() =
    RolePermissionsEntity(
        id = id,
        roleId = roleId,
        permissionId = permissionId
    )

fun RolePermissionsEntity.toDomain() =
    RolePermission(
        id = id,
        roleId = roleId,
        permissionId = permissionId
    )