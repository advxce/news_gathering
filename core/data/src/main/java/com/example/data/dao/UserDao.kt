package com.example.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.data.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Query("SELECT * FROM user")
    fun getAllUsers(): Flow<List<UserEntity>>

    @Query("SELECT * FROM user WHERE name LIKE :name || '%'")
    fun searchUserByName(name: String): Flow<List<UserEntity>>

    @Query("SELECT * FROM user WHERE name LIKE :username || '%'")
    fun searchUserByUsername(username: String): Flow<List<UserEntity>>

    @Query("SELECT * FROM user WHERE id = :userId")
    suspend fun getUserById(userId: Long): UserEntity

    @Transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<UserEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun createUser(user: UserEntity)

    @Update
    suspend fun updateUser(user: UserEntity)

    @Delete
    suspend fun deleteUser(user: UserEntity)


    @Query("SELECT * FROM user WHERE username = :username")
    suspend fun getUserByUsername(username: String): UserEntity?

    @Query("SELECT * FROM user WHERE email = :email")
    suspend fun getUserByEmail(email: String): UserEntity?

    @Query("SELECT * FROM user WHERE isAuthenticated = 1 LIMIT 1")
    fun getAuthenticatedUser(): Flow<UserEntity?>

    @Query("UPDATE user SET isAuthenticated = 0, token = NULL")
    suspend fun logoutAllUsers()

    @Query("UPDATE user SET isAuthenticated = 0, token = NULL WHERE id = :userId")
    suspend fun logoutUser(userId: Long)

    @Query("SELECT EXISTS(SELECT 1 FROM user WHERE isAuthenticated = 1)")
    suspend fun hasAuthenticatedUser(): Boolean

}