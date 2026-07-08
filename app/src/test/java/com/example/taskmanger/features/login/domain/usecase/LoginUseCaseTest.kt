package com.example.taskmanger.features.login.domain.usecase

import com.example.taskmanger.features.login.domain.model.User
import com.example.taskmanger.features.login.domain.repository.LoginRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

/**
 * Unit tests for [LoginUseCase].
 */
class LoginUseCaseTest {

    @Mock
    private lateinit var repository: LoginRepository

    private lateinit var loginUseCase: LoginUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        loginUseCase = LoginUseCase(repository)
    }

    @Test
    fun `login with empty username returns failure`() = runTest {
        val result = loginUseCase("", "password")
        assertTrue(result.isFailure)
        assertEquals("Username and password cannot be empty", result.exceptionOrNull()?.message)
    }

    @Test
    fun `login with valid credentials returns success`() = runTest {
        val user = User("1", "admin", "admin@example.com", "token")
        `when`(repository.login("admin", "password")).thenReturn(Result.success(user))

        val result = loginUseCase("admin", "password")

        assertTrue(result.isSuccess)
        assertEquals(user, result.getOrNull())
    }
}
