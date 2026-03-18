package com.example.data.repository

import com.example.data.dao.PermissionDao
import com.example.data.entity.PermissionEntity
import com.example.data.mapper.toDTO
import com.example.data.mapper.toEntity
import com.example.network.api.PermissionsApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.flow.Flow
import java.io.IOException
import javax.inject.Inject

class PermissionRepository @Inject constructor(
    private val permissionDao: PermissionDao,
    private val permissionsApi: PermissionsApi,
    private val networkChecker: NetworkChecker
) {

    fun getAllPermissions(): Flow<List<PermissionEntity>> {
        return permissionDao.getAllPermissions()
    }


    suspend fun getPermissionsForRole(roleId: Long): List<PermissionEntity> {
        return permissionDao.getPermissionsForRole(roleId)
    }


    suspend fun createPermission(permissionEntity: PermissionEntity): PermissionEntity {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }

        val response = permissionsApi.createPermission(permissionEntity.toDTO())

        if (!response.isSuccessful) {
            throw IOException("Failed to create permission: ${response.code()}")
        }

        val createdPermission = response.body()
            ?: throw IllegalStateException("Server returned empty body")

        permissionDao.insertPermission(createdPermission.toEntity())

        return createdPermission.toEntity()
    }


}