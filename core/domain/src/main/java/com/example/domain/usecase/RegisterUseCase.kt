package com.example.domain.usecase

import com.example.domain.model.User
import com.example.domain.repository.AuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RegisterUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        username:String,
        password: String,
        email: String):Result<User> = withContext(Dispatchers.IO){
        return@withContext when {
            username.isBlank() -> Result.failure(IllegalArgumentException("Введите имя пользователя"))
            password.length < 6 -> Result.failure(IllegalArgumentException("Пароль должен содержать минимум 6 символов"))
            !isValidEmail(email) -> Result.failure(IllegalArgumentException("wrong email"))
            else -> authRepository.register(username, email, password)
        }
    }

    private fun isValidEmail(email: String): Boolean {
        val atIndex = email.indexOf('@')
        if (atIndex < 1) return false

        val dotIndex = email.lastIndexOf('.')
        if (dotIndex < atIndex + 2) return false

        val allowedBeforeAt = Regex("^[a-zA-Z0-9._%+-]+$")
        val allowedAfterAt = Regex("^[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")

        val beforeAt = email.substring(0, atIndex)
        val afterAt = email.substring(atIndex + 1)

        return allowedBeforeAt.matches(beforeAt) && allowedAfterAt.matches(afterAt)
    }
}