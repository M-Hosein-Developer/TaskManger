package com.example.taskmanger.features.login.data.repository

import com.example.taskmanger.features.login.data.mapper.LoginMapper
import com.example.taskmanger.features.login.domain.model.User
import com.example.taskmanger.features.login.domain.repository.LoginRepository
import kotlinx.coroutines.delay
import javax.inject.Inject

/**
 * Implementation of [LoginRepository].
 */
class LoginRepositoryImpl @Inject constructor() : LoginRepository {
    override suspend fun login(username: String, password: String): Result<User> {
        // Simulate network call
        delay(2000)
        
        return if (username == "admin" && password == "password") {
            Result.success(
                LoginMapper.mapToDomain(
                    id = "1",
                    username = "admin",
                    email = "admin@example.com",
                    token = "fake-jwt-token"
                )
            )
        } else {
            Result.failure(Exception("Invalid credentials"))
        }
    }
}
