package com.example.data.mapper

import com.example.data.entity.UserEntity
import com.example.data.mapper.utils.mapRoleEnumToId
import com.example.data.mapper.utils.mapRoleIdToEnum
import com.example.domain.model.User
import com.example.network.dto.user.UserDTO

fun UserDTO.toEntity(): UserEntity =
    UserEntity(
        id = id,
        username = username,
        email = email,
        roleId = roleId,
        name = name
    )

fun UserEntity.toDTO(): UserDTO =
    UserDTO(
        id = id,
        username = username,
        email = email,
        roleId = roleId,
        name = name
    )

fun User.toEntity() =
    UserEntity(
        id = id,
        username = username,
        email = email,
        roleId = mapRoleEnumToId(role),
        name = name ?: "",
        token = token,
        isAuthenticated = isAuthenticated
    )

fun UserEntity.toDomain() =
    User(
        id = id ?: System.currentTimeMillis(),
        username = username,
        email = email ?: "",
        role = mapRoleIdToEnum(roleId ?: 1),
        name = name,
        token = token,
        isAuthenticated = isAuthenticated
    )