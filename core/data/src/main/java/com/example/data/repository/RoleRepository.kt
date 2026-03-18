package com.example.data.repository

import android.util.Log
import com.example.data.dao.RoleDao
import com.example.data.entity.RoleEntity
import com.example.data.mapper.toDTO
import com.example.data.mapper.toEntity
import com.example.network.api.RolesApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import java.io.IOException
import javax.inject.Inject

class RoleRepository @Inject constructor(
    private val roleDao: RoleDao,
    private val rolesApi: RolesApi,
    private val networkChecker: NetworkChecker
) {

    fun getAllRoles(): Flow<List<RoleEntity>> = flow {
        emitAll(roleDao.getAllRoles())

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

    suspend fun createRole(roleEntity: RoleEntity): RoleEntity {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }

        val response = rolesApi.createRole(roleEntity.toDTO())

        if (!response.isSuccessful) {
            throw IOException("Failed to create role: ${response.code()}")
        }

        val createdRole = response.body()
            ?: throw IllegalStateException("Server returned empty body")

        val roleToSave = createdRole.toEntity()
        roleDao.createRole(roleToSave)

        return roleToSave
    }

}