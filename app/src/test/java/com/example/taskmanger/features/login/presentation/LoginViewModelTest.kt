package com.example.taskmanger.features.login.presentation

import com.example.taskmanger.features.login.domain.model.User
import com.example.taskmanger.features.login.domain.usecase.LoginUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

/**
 * Unit tests for [LoginViewModel].
 */
@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    @Mock
    private lateinit var loginUseCase: LoginUseCase

    private lateinit var viewModel: LoginViewModel
    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel(loginUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is correct`() {
        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertEquals("", state.username)
        assertEquals("", state.password)
        assertNull(state.error)
        assertNull(state.user)
    }

    @Test
    fun `OnUsernameChanged updates state`() {
        viewModel.onIntent(LoginContract.Intent.OnUsernameChanged("testuser"))
        assertEquals("testuser", viewModel.state.value.username)
    }

    @Test
    fun `OnPasswordChanged updates state`() {
        viewModel.onIntent(LoginContract.Intent.OnPasswordChanged("password123"))
        assertEquals("password123", viewModel.state.value.password)
    }

    @Test
    fun `OnLoginClicked success updates state and emits effect`() = runTest {
        val user = User("1", "admin", "admin@example.com", "token")
        `when`(loginUseCase("", "")).thenReturn(Result.success(user))

        val effects = mutableListOf<LoginContract.Effect>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.effect.collect { effects.add(it) }
        }

        viewModel.onIntent(LoginContract.Intent.OnLoginClicked)

        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(user, state.user)
        assertNull(state.error)

        assertTrue(effects.first() is LoginContract.Effect.NavigateToHome)
        job.cancel()
    }

    @Test
    fun `OnLoginClicked failure updates state with error`() = runTest {
        val errorMessage = "Invalid credentials"
        `when`(loginUseCase("", "")).thenReturn(Result.failure(Exception(errorMessage)))

        viewModel.onIntent(LoginContract.Intent.OnLoginClicked)

        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertNull(state.user)
        assertEquals(errorMessage, state.error)
    }
}
