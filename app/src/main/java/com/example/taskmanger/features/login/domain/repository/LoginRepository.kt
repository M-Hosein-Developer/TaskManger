package com.example.taskmanger.features.login.domain.repository

import com.example.taskmanger.features.login.domain.model.User

/**
 * Interface for Login repository.
 */
interface LoginRepository {
    /**
     * Authenticates the user with username and password.
     */
    suspend fun login(username: String, password: String): Result<User>
}
