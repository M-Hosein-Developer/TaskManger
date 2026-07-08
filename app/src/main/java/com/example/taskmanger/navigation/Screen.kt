package com.example.taskmanger.navigation

import kotlinx.serialization.Serializable

/**
 * Sealed class representing screens in the app for Navigation 3.
 */
@Serializable
sealed interface Screen {
    @Serializable
    data object Login : Screen
    
    @Serializable
    data object Home : Screen
}
