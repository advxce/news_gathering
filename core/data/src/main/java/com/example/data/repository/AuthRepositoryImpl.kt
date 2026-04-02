package com.example.data.repository

import android.util.Log
import com.example.data.dao.UserDao
import com.example.data.entity.UserEntity
import com.example.data.mapper.toDomain
import com.example.data.mapper.utils.createAuthenticatedUserEntity
import com.example.domain.model.User
import com.example.domain.repository.AuthRepository
import com.example.network.api.AuthApi
import com.example.network.dto.auth.LoginBody
import com.example.network.dto.auth.RegisterBody
import com.example.network.utils.NetworkChecker
import com.example.network.utils.TokenStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
    private val userDao: UserDao,
    private val tokenStorage: TokenStorage,
    private val networkChecker: NetworkChecker,
) : AuthRepository {

    override suspend fun login(
        username: String,
        password: String
    ): Result<User> {
        if (!networkChecker.hasInternetConnection()) {
            return Result.failure(IOException("No internet connection"))
        }

        return try {
            val response = authApi.login(LoginBody(username, password))
            if(!response.isSuccessful){
                val errorBody = response.errorBody()?.string()
                return Result.failure(
                    when (response.code()) {
                        401 -> IOException("Invalid username or password")
                        404 -> IOException("User not found")
                        else -> IOException("Server error: ${response.code()} - $errorBody")
                    }
                )
            }
            val loginResponse = response.body()
                ?: return Result.failure(IllegalStateException("Empty response from server"))

            tokenStorage.saveToken(loginResponse.token)
            var userEntity = userDao.getUserByUsername(username)
            if (userEntity == null) {
                userEntity = createAuthenticatedUserEntity(
                    username = username,
                    email = "",
                    token = loginResponse.token
                )
                userDao.createUser(userEntity)
            } else {
                userEntity = userEntity.copy(
                    token = loginResponse.token,
                    isAuthenticated = true,
                    lastLoginTime = System.currentTimeMillis()
                )
                userDao.updateUser(userEntity)
            }
            Result.success(userEntity.toDomain())

        } catch (e: Exception) {
            Result.failure(IOException("Ошибка входа: ${e.message}"))
        }
    }

    override suspend fun register(
        username: String,
        email: String,
        password: String
    ): Result<User> {
        if (!networkChecker.hasInternetConnection()) {
            return Result.failure(IOException("No connection to internet"))
        }
        val existingUser = userDao.getUserByUsername(username)
        if (existingUser != null) {
            return Result.failure(IllegalArgumentException("User with this username is already exist"))
        }

        val existingEmail = userDao.getUserByEmail(email)
        if (existingEmail != null) {
            return Result.failure(IllegalArgumentException("This email is already exist"))
        }
        return try {
            val registerResponse = authApi.register(RegisterBody(username, password, email))

            val responseString = registerResponse.string()
            if (responseString.isBlank()) {
                return Result.failure(IOException("Empty response from server"))
            }

            val loginResponse = authApi.login(LoginBody(username, password))

            if (!loginResponse.isSuccessful) {
                return Result.failure(IOException("Auto-login failed after registration"))
            }

            val loginBody = loginResponse.body()
                ?: return Result.failure(IllegalStateException("Empty login response"))
            tokenStorage.saveToken(loginBody.token)
            val userEntity = UserEntity(
                username = username,
                email = email,
                name = username,
                roleId = 1,
                token = loginBody.token,
                isAuthenticated = true,
                lastLoginTime = System.currentTimeMillis()
            )

            userDao.createUser(userEntity)

            Result.success(userEntity.toDomain())

        } catch (e: Exception) {
            Log.e("AuthRepo", "Registration failed", e)
            Result.failure(e)
        }
    }

    override suspend fun logout() {
        userDao.logoutAllUsers()

        tokenStorage.clear()
    }

    override fun getCurrentUser(): Flow<User?> {
        return userDao.getAuthenticatedUser().map { entity ->
            entity?.toDomain()
        }
    }

    override suspend fun isUserLoggedIn(): Boolean {
        return userDao.hasAuthenticatedUser()
    }
}