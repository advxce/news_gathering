package com.example.data.repository

import android.util.Log
import com.example.data.dao.RoleDao
import com.example.data.entity.RoleEntity
import com.example.data.mapper.toDTO
import com.example.data.mapper.toDomain
import com.example.data.mapper.toEntity
import com.example.domain.model.Role
import com.example.domain.repository.RoleRepository
import com.example.network.api.RolesApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

class RoleRepositoryImpl @Inject constructor(
    private val roleDao: RoleDao,
    private val rolesApi: RolesApi,
    private val networkChecker: NetworkChecker
): RoleRepository {

    override fun getAllRoles(): Flow<List<Role>> = flow {
        val roleFlow = roleDao.getAllRoles().map { it.map { it.toDomain() } }
        emitAll(roleFlow)

        if (networkChecker.hasInternetConnection()) {
            try {
                val response = rolesApi.getAllRoles()
                if (response.isSuccessful) {
                    response.body()?.let { remoteRoles ->
                        val roles = remoteRoles.map { it.toEntity() }
                        roleDao.insertRoles(roles)
                    }
                }
            } catch (e: Exception) {
                Log.e("RolePermissionRepo", "Error fetching roles", e)
            }
        }
    }

    override suspend fun createRole(role: Role): Role {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }
        val roleEntity = role.toEntity()
        val response = rolesApi.createRole(roleEntity.toDTO())

        if (!response.isSuccessful) {
            throw IOException("Failed to create role: ${response.code()}")
        }

        val createdRole = response.body()
            ?: throw IllegalStateException("Server returned empty body")

        val roleToSave = createdRole.toEntity()
        roleDao.createRole(roleToSave)

        return roleToSave.toDomain()
    }

}