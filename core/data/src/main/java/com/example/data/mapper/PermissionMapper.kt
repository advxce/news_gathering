package com.example.data.mapper

import com.example.data.entity.PermissionEntity
import com.example.domain.model.Permission
import com.example.network.dto.permission.PermissionDTO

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

fun Permission.toEntity() =
    PermissionEntity(
        id = id,
        code = code,
        description = description
    )

fun PermissionEntity.toDomain() =
    Permission(
        id = id,
        code = code,
        description = description ?: ""
    )