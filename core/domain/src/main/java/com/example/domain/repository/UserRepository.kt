package com.example.domain.repository

import com.example.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    fun getAllUsers(): Flow<List<User>>

    fun searchUserByName(name: String): Flow<List<User>>

    fun searchUserByUsername(username: String): Flow<List<User>>

    suspend fun getUserById(userId: Long): User

    suspend fun createUser(user: User): User

    suspend fun updateUser(user: User): User

    suspend fun deleteUser(user: User)

}