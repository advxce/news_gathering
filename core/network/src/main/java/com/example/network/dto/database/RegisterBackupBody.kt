package com.example.network.dto.database

import kotlinx.serialization.Serializable

@Serializable
data class RegisterBackupBody(
    val path: String
)

