package com.example.taskmanger.features.login.domain.usecase

import com.example.taskmanger.features.login.domain.model.User
import com.example.taskmanger.features.login.domain.repository.LoginRepository
import javax.inject.Inject

/**
 * Use case for performing user login.
 */
class LoginUseCase @Inject constructor(
    private val repository: LoginRepository
) {
    /**
     * Executes the login use case.
     */
    suspend operator fun invoke(username: String, password: String): Result<User> {
        if (username.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Username and password cannot be empty"))
        }
        return repository.login(username, password)
    }
}
