package com.example.domain.repository

import com.example.domain.model.Role
import kotlinx.coroutines.flow.Flow

interface RoleRepository {

    fun getAllRoles(): Flow<List<Role>>

    suspend fun createRole(role: Role): Role

}