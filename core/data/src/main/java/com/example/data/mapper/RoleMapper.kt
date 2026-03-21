package com.example.data.mapper

import com.example.data.entity.RoleEntity
import com.example.domain.model.Role
import com.example.network.dto.role.RoleDTO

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

fun Role.toEntity(): RoleEntity {
    val (id, name, description) = when (this) {
        Role.USER -> Triple(1L, "USER", "Обычный пользователь")
        Role.MODERATOR -> Triple(2L, "MODERATOR", "Модератор")
        Role.ADMIN -> Triple(3L, "ADMIN", "Администратор")
    }
    return RoleEntity(
        id = id,
        name = name,
        description = description
    )
}

fun RoleEntity.toDomain(): Role {
    return when (name.uppercase()) {
        "ADMIN" -> Role.ADMIN
        "MODERATOR" -> Role.MODERATOR
        else -> Role.USER
    }
}