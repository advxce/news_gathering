package com.example.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.entity.PermissionEntity
import com.example.data.entity.RolePermissionsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PermissionDao {

    @Query("SELECT * FROM permission")
    fun getAllPermissions(): Flow<List<PermissionEntity>>

    @Query("""
        SELECT p.* FROM permission p
        INNER JOIN `role-permission` rp ON p.id = rp.permissionId
        WHERE rp.roleId = :roleId
    """)
    suspend fun getPermissionsForRole(roleId: Long): List<PermissionEntity>

    @Insert
    suspend fun assignPermissionToRole(rolePermission: RolePermissionsEntity)

    @Query("DELETE FROM `role-permission` WHERE roleId = :roleId AND permissionId = :permissionId")
    suspend fun removePermissionFromRole(roleId: Long, permissionId: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRolePermission(rolePermission: RolePermissionsEntity)

    @Query("SELECT * FROM `role-permission`")
    suspend fun getAllRolePermissions(): List<RolePermissionsEntity>

    @Delete
    suspend fun deleteRolePermission(rolePermission: RolePermissionsEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPermission(permission: PermissionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllPermissions(permissions: List<PermissionEntity>)

    @Query("DELETE FROM permission WHERE id = :id")
    suspend fun deletePermissionById(id: Long)

}