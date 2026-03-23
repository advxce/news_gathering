package com.example.data.repository

import android.util.Log
import com.example.data.dao.PermissionDao
import com.example.data.entity.RolePermissionsEntity
import com.example.data.mapper.toDomain
import com.example.domain.model.RolePermission
import com.example.domain.repository.RolePermissionRepository
import com.example.network.api.RolePermissionApi
import com.example.network.dto.rolePermission.RolePermissionDTO
import com.example.network.utils.NetworkChecker
import java.io.IOException
import javax.inject.Inject

class RolePermissionRepositoryImpl @Inject constructor(
    private val permissionDao: PermissionDao,
    private val rolePermissionApi: RolePermissionApi,
    private val networkChecker: NetworkChecker
): RolePermissionRepository {


    override suspend fun assignPermissionToRole(
        roleId: Long,
        permissionId: Long
    ): RolePermission {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }

        val rolePermissionDTO = RolePermissionDTO(
            id = null,
            roleId = roleId,
            permissionId = permissionId
        )

        val response = rolePermissionApi.createRolePermission(rolePermissionDTO)

        if (!response.isSuccessful) {
            throw IOException("Failed to assign permission: ${response.code()}")
        }

        val created = response.body()
            ?: throw IllegalStateException("Server returned empty body")

        val relation = RolePermissionsEntity(
            roleId = created.roleId,
            permissionId = created.permissionId,
            id = created.id ?: -1
        )
        permissionDao.assignPermissionToRole(relation)
        val result = relation.toDomain()
        return result
    }

    override suspend fun removePermissionFromRole(
        roleId: Long,
        permissionId: Long
    ) {
        permissionDao.removePermissionFromRole(roleId, permissionId)
    }

    override suspend fun getAllRolePermissions(): List<RolePermission> {
        if (networkChecker.hasInternetConnection()) {
            try {
                val response = rolePermissionApi.getAllRolePermissions()
                if (response.isSuccessful) {
                    response.body()?.let { relations ->
                        relations.forEach { dto ->
                            val entity = RolePermissionsEntity(
                                roleId = dto.roleId,
                                permissionId = dto.permissionId,
                                id = dto.id?: -1
                            )
                            permissionDao.assignPermissionToRole(entity)
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e("RolePermissionRepo", "Error fetching role-permissions", e)
            }
        }


        return permissionDao.getAllRolePermissions().map { it.toDomain() }
    }


}