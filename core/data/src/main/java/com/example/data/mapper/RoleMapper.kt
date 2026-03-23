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
        Role.QUEST -> Triple(1L, "QUEST", "Обычный пользователь")
        Role.USER -> Triple(2L, "USER", "Модератор")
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
        "USER" -> Role.USER
        else -> Role.QUEST
    }
}