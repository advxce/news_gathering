package com.example.data.mapper.utils

import com.example.data.entity.UserEntity
import com.example.domain.model.Role

fun createAuthenticatedUserEntity(
    username: String,
    email: String,
    token: String,
    roleId: Long = 1
): UserEntity {
    return UserEntity(
        username = username,
        name = username,
        email = email,
        roleId = roleId,
        token = token,
        isAuthenticated = true,
        lastLoginTime = System.currentTimeMillis()
    )
}

fun mapRoleIdToEnum(roleId: Long): Role {
    return when (roleId) {
        1L -> Role.QUEST
        2L -> Role.USER
        3L -> Role.ADMIN
        else -> Role.QUEST
    }
}

fun mapRoleEnumToId(role: Role): Long {
    return when (role) {
        Role.QUEST -> 1L
        Role.USER -> 2L
        Role.ADMIN -> 3L
    }
}