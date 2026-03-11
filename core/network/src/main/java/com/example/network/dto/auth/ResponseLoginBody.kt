package com.example.network.dto.auth

import kotlinx.serialization.Serializable

@Serializable
data class ResponseLoginBody(
    val token: String
)
