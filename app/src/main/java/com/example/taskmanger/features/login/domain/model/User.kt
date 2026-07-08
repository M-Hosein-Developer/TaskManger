package com.example.taskmanger.features.login.domain.model

/**
 * Domain model representing a User.
 */
data class User(
    val id: String,
    val username: String,
    val email: String,
    val token: String
)
