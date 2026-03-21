package com.example.domain.repository

import com.example.domain.model.Permission
import kotlinx.coroutines.flow.Flow

interface PermissionRepository {

    fun getAllPermissions(): Flow<List<Permission>>

    suspend fun getPermissionsForRole(roleId: Long): List<Permission>

    suspend fun createPermission(permission: Permission): Permission

}