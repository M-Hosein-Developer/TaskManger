package com.example.taskmanger.features.login.presentation

import com.example.taskmanger.features.login.domain.model.User

/**
 * Contract for the Login screen.
 */
class LoginContract {

    /**
     * UI State for the Login screen.
     */
    data class State(
        val isLoading: Boolean = false,
        val username: String = "",
        val password: String = "",
        val error: String? = null,
        val user: User? = null
    )

    /**
     * UI Intent for the Login screen.
     */
    sealed interface Intent {
        data class OnUsernameChanged(val username: String) : Intent
        data class OnPasswordChanged(val password: String) : Intent
        data object OnLoginClicked : Intent
        data object OnErrorDismissed : Intent
    }

    /**
     * UI Effect for the Login screen.
     */
    sealed interface Effect {
        data object NavigateToHome : Effect
        data class ShowToast(val message: String) : Effect
    }
}
