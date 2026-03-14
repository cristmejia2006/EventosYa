package com.example.eventosya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eventosya.data.preferences.ThemePreferences
import com.example.eventosya.ui.screens.admin.AdminNavigationContainer
import com.example.eventosya.ui.screens.login.LoginScreen
import com.example.eventosya.ui.screens.login.LoginViewModel
import com.example.eventosya.ui.screens.register.RegisterScreen
import com.example.eventosya.ui.theme.EventosYATheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val preferences = remember { ThemePreferences(context.applicationContext) }
            val dynamicColorEnabled by preferences.dynamicColorEnabled.collectAsState(initial = false)
            val highContrastEnabled by preferences.highContrastEnabled.collectAsState(initial = false)

            var currentUser by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser) }
            var showRegister by remember { mutableStateOf(false) }

            EventosYATheme(
                dynamicColor = dynamicColorEnabled
            ) {
                when {
                    currentUser != null -> {
                        AdminNavigationContainer(onLogout = { currentUser = null })
                    }
                    showRegister -> {
                        RegisterScreen(
                            onRegisterSuccess = { 
                                currentUser = FirebaseAuth.getInstance().currentUser
                                showRegister = false
                            },
                            onBack = { showRegister = false }
                        )
                    }
                    else -> {
                        val loginViewModel: LoginViewModel = viewModel()
                        LoginScreen(
                            viewModel = loginViewModel,
                            onLoginSuccess = {
                                currentUser = FirebaseAuth.getInstance().currentUser
                            },
                            onNavigateToRegister = { showRegister = true }
                        )
                    }
                }
            }
        }
    }
}
