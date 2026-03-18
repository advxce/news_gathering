package com.example.data.mapper

import com.example.data.entity.UserEntity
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