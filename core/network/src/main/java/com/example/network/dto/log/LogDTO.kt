package com.example.network.dto.log

import kotlinx.serialization.Serializable

@Serializable
data class LogDTO(
    val id: Long? = null,
    val userId: Long,
    val action: String,
    val entityType: String? = null,
    val entityId: Long? = null,
)
