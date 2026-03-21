package com.example.data.repository

import com.example.data.dao.PermissionDao
import com.example.data.entity.PermissionEntity
import com.example.data.mapper.toDTO
import com.example.data.mapper.toDomain
import com.example.data.mapper.toEntity
import com.example.domain.model.Permission
import com.example.domain.repository.PermissionRepository
import com.example.network.api.PermissionsApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

class PermissionRepositoryImpl @Inject constructor(
    private val permissionDao: PermissionDao,
    private val permissionsApi: PermissionsApi,
    private val networkChecker: NetworkChecker
) : PermissionRepository {

    override fun getAllPermissions(): Flow<List<Permission>> {
        return permissionDao.getAllPermissions().map { it.map { it.toDomain() } }
    }


    override suspend fun getPermissionsForRole(roleId: Long): List<Permission> {
        return permissionDao.getPermissionsForRole(roleId).map { it.toDomain() }
    }


    override suspend fun createPermission(permission: Permission): Permission {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }
        val permissionEntity = permission.toEntity()
        val response = permissionsApi.createPermission(permissionEntity.toDTO())

        if (!response.isSuccessful) {
            throw IOException("Failed to create permission: ${response.code()}")
        }

        val createdPermission = response.body()
            ?: throw IllegalStateException("Server returned empty body")

        permissionDao.insertPermission(createdPermission.toEntity())
        val localPermission = createdPermission.toEntity()
        return localPermission.toDomain()
    }


}