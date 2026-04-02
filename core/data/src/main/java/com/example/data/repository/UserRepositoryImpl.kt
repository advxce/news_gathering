package com.example.data.repository

import android.util.Log
import com.example.data.dao.UserDao
import com.example.data.entity.UserEntity
import com.example.data.mapper.toDTO
import com.example.data.mapper.toDomain
import com.example.data.mapper.toEntity
import com.example.domain.model.User
import com.example.domain.repository.UserRepository
import com.example.network.api.UserApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import okhttp3.Dispatcher
import okio.IOException
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao,
    private val userApi: UserApi,
    private val networkChecker: NetworkChecker
) : UserRepository {

    override fun getAllUsers(): Flow<List<User>> {
        return flow {
            val userDomain = userDao.getAllUsers().map { it.map { it.toDomain() } }
            emitAll(userDomain)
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

    override fun searchUserByName(name: String): Flow<List<User>> {
        return userDao.searchUserByName(name).map { it.map { it.toDomain() } }
    }

    override fun searchUserByUsername(username: String): Flow<List<User>> {
        return userDao.searchUserByUsername(username).map { it.map { it.toDomain() } }
    }

    override suspend fun getUserById(userId: Long): User =
        userDao.getUserById(userId).toDomain()

    override suspend fun createUser(user: User): User {

        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }

        val userEntity = user.toEntity()
        val response = userApi.createUser(userEntity.toDTO())
        if (!response.isSuccessful) {
            throw IOException("No answer from server")
        }

        val createdUser = response.body()
            ?: throw IllegalStateException("Server returned empty body with success code")

        userDao.createUser(createdUser.toEntity())
        val localCreatedUser = createdUser.toEntity()
        return localCreatedUser.toDomain()
    }


    override suspend fun updateUser(user: User): User {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }
        val userEntity = user.toEntity()
        val userId = userEntity.id ?: throw IllegalArgumentException("Not found user with this ID")

        val response = userApi.updateUser(userId, userEntity.toDTO())
        if (!response.isSuccessful) {
            throw IOException("no answer from server")
        }

        val updatedUser = response.body()
            ?: throw IllegalStateException("Server returned empty body with success code")

        userDao.updateUser(updatedUser.toEntity())
        val localUpdatedUser = updatedUser.toEntity()
        return localUpdatedUser.toDomain()
    }

    override suspend fun deleteUser(user: User) {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }
        val userEntity = user.toEntity()
        val userId = userEntity.id ?: throw IllegalArgumentException("Not found user with this ID")

        try {
            userApi.deleteUserById(userId)

            userDao.deleteUser(userEntity)
        } catch (e: Exception) {
            throw e
        }
    }

}