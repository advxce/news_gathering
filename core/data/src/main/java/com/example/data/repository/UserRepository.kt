package com.example.data.repository

import android.util.Log
import com.example.data.dao.UserDao
import com.example.data.entity.UserEntity
import com.example.data.mapper.toDTO
import com.example.data.mapper.toEntity
import com.example.network.api.UserApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import okio.IOException
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val userDao: UserDao,
    private val userApi: UserApi,
    private val networkChecker: NetworkChecker
) {

    fun getAllUsers(): Flow<List<UserEntity>> {
        return flow {

            emitAll(userDao.getAllUsers())
            if (networkChecker.hasInternetConnection()) {
                try {
                    val response = userApi.getAllUsers()
                    if (response.isSuccessful) {
                        response.body()?.let { remoteUsers ->
                            val users = remoteUsers.map { it.toEntity() }
                            userDao.insertUsers(users)
                        }
                    }
                } catch (e: Exception) {
                    Log.e("REPO", "Error refreshing users", e)
                }
            }
        }
    }

    fun searchUserByName(name: String): Flow<List<UserEntity>> {
        return userDao.searchUserByName(name)
    }

    fun searchUserByUsername(username: String): Flow<List<UserEntity>> {
        return userDao.searchUserByUsername(username)
    }

    suspend fun getUserById(userId: Long): UserEntity =
        userDao.getUserById(userId)

    suspend fun createUser(userEntity: UserEntity): UserEntity {

        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }


        val response = userApi.createUser(userEntity.toDTO())
        if (!response.isSuccessful) {
            throw IOException("No answer from server")
        }

        val createdUser = response.body()
            ?: throw IllegalStateException("Server returned empty body with success code")

        userDao.createUser(createdUser.toEntity())

        return createdUser.toEntity()
    }


    suspend fun updateUser(userEntity: UserEntity): UserEntity {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }

        val userId = userEntity.id ?: throw IllegalArgumentException("Not found user with this ID")

        val response = userApi.updateUser(userId, userEntity.toDTO())
        if (!response.isSuccessful) {
            throw IOException("no answer from server")
        }

        val updatedUser = response.body()
            ?: throw IllegalStateException("Server returned empty body with success code")

        userDao.updateUser(updatedUser.toEntity())

        return updatedUser.toEntity()
    }

    suspend fun deleteUser(userEntity: UserEntity){
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }

        val userId = userEntity.id ?: throw IllegalArgumentException("Not found user with this ID")

        try {
            userApi.deleteUserById(userId)

            userDao.deleteUser(userEntity)
        } catch (e: Exception){
            throw e
        }
    }

}