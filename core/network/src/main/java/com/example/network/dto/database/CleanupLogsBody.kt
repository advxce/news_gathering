package com.example.network.dto.database

import kotlinx.serialization.Serializable

@Serializable
data class CleanupLogsBody(
    val days: Int
)
