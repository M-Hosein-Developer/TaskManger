package com.example.taskmanger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.taskmanger.features.login.presentation.LoginScreen
import com.example.taskmanger.navigation.Screen
import com.example.taskmanger.ui.theme.TaskMangerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskMangerTheme {
                val backStack = remember { mutableStateListOf<Screen>(Screen.Login) }

                NavDisplay(
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    entryProvider = { key ->
                        when (key) {
                            Screen.Login -> NavEntry(key) {
                                LoginScreen(
                                    onNavigateToHome = {
                                        backStack.add(Screen.Home)
                                    }
                                )
                            }
                            Screen.Home -> NavEntry(key) {
                                Text("Home Screen")
                            }
                        }
                    }
                )
            }
        }
    }
}
