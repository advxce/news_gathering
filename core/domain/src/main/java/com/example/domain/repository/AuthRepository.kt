package com.example.domain.repository

import com.example.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun login(username:String, password: String): Result<User>

    suspend fun register(username: String, email: String, password: String): Result<User>

    suspend fun logout()

    fun getCurrentUser(): Flow<User?>

    suspend fun isUserLoggedIn(): Boolean

}