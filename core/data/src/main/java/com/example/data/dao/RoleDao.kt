package com.example.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.data.entity.RoleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RoleDao {

    @Query("UPDATE user SET roleId = :roleId WHERE id = :userId")
    suspend fun assignRoleToUser(userId: Long, roleId: Long)

    @Query("SELECT * FROM role")
    fun getAllRoles(): Flow<List<RoleEntity>>

    @Insert
    suspend fun createRole(role: RoleEntity)

    @Update
    suspend fun updateRole(role: RoleEntity)

    @Delete
    suspend fun deleteRole(role: RoleEntity)

    @Insert
    suspend fun insertRoles(roles: List<RoleEntity>)
}