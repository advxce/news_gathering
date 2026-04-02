package com.example.network.dto.category

import kotlinx.serialization.Serializable

@Serializable
data class CategoryDTO(
    val id: Long? = null,
    val name: String,
    val description: String? = null
)
