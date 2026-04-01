package com.example.domain.usecase

import android.util.Log
import com.example.domain.model.User
import com.example.domain.repository.AuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LoginUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(username: String, password: String): Result<User> = withContext(
        Dispatchers.IO) {
        return@withContext authRepository.login(username, password)
    }
}
