package com.example.network.dto.tag

import kotlinx.serialization.Serializable

@Serializable
data class TagDTO(
    val id: Long? = null,
    val name: String
)
