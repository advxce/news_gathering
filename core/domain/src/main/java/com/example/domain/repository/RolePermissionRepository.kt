package com.example.domain.repository

import com.example.domain.model.RolePermission

interface RolePermissionRepository {

    suspend fun assignPermissionToRole(roleId: Long, permissionId: Long): RolePermission

    suspend fun removePermissionFromRole(roleId: Long, permissionId: Long)

    suspend fun getAllRolePermissions():List<RolePermission>
}