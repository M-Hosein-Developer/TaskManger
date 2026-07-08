package com.example.taskmanger.features.login.data.mapper

import com.example.taskmanger.features.login.domain.model.User

/**
 * Mapper for Login related models.
 */
object LoginMapper {
    /**
     * Maps a simulated response to a domain [User].
     */
    fun mapToDomain(id: String, username: String, email: String, token: String): User {
        return User(
            id = id,
            username = username,
            email = email,
            token = token
        )
    }
}
