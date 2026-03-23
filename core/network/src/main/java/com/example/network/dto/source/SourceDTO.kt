package com.example.network.dto.source

import kotlinx.serialization.Serializable

@Serializable
data class SourceDTO(
    val id: Long? = null,
    val name: String,
    val baseUrl: String? = null,
    val rssUrl: String? = null,
    val active: Boolean = true
)
