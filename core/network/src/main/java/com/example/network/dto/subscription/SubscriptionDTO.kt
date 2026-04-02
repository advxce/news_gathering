package com.example.network.dto.subscription

import kotlinx.serialization.Serializable

@Serializable
data class SubscriptionDTO(
    val id: Long? = null,
    val userId: Long,
    val categoryId: Long? = null,
    val sourceId: Long? = null,
)
