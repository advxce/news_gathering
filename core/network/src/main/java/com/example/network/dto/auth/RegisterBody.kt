package com.example.network.dto.auth

import kotlinx.serialization.Serializable

@Serializable
data class RegisterBody(
    val username: String,
    val password: String,
    val email:String
)
