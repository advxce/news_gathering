package com.example.auth.mapper

import com.example.auth.model.UserUi
import com.example.domain.model.Role
import com.example.domain.model.User

fun User.toUi() =
    UserUi(
        id = id,
        username = username,
        email = email,
        role = role.name,
        displayName = buildDisplayName(this),
        isAdmin = role.name == "ADMIN"
    )

fun UserUi.toDomain() =
    User(
        id = id,
        username = username,
        email = email,
        role = mapStringToRole(role)
    )

private fun mapStringToRole(roleString: String): Role {
    return when (roleString.uppercase()) {
        "ADMIN" -> Role.ADMIN
        "MODERATOR" -> Role.MODERATOR
        "USER" -> Role.USER
        else -> Role.USER
    }
}

private fun buildDisplayName(user: User): String {
    return when {
        user.username.isNotBlank() -> user.username
        user.email.isNotBlank() -> user.email.substringBefore('@')
        else -> "User ${user.id}"
    }
}