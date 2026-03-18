package com.example.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "role-permission",
)
data class RolePermissionsEntity(
    @PrimaryKey
    val id:Long,
    val roleId:Long,
    val permissionId:Long,
)
