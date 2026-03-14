package com.example.eventosya.ui.screens.register

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isRegisterSuccess: Boolean = false
)

class RegisterViewModel : ViewModel() {

    var uiState by mutableStateOf(RegisterUiState())
        private set

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    fun onNameChange(name: String) {
        uiState = uiState.copy(name = name, nameError = null)
    }

    fun onEmailChange(email: String) {
        uiState = uiState.copy(email = email, emailError = null)
    }

    fun onPasswordChange(password: String) {
        uiState = uiState.copy(password = password, passwordError = null)
    }

    fun onConfirmPasswordChange(password: String) {
        uiState = uiState.copy(confirmPassword = password, confirmPasswordError = null)
    }

    private fun validateForm(): Boolean {
        var isValid = true
        if (uiState.name.isBlank()) {
            uiState = uiState.copy(nameError = "El nombre es obligatorio")
            isValid = false
        }
        if (uiState.email.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(uiState.email).matches()) {
            uiState = uiState.copy(emailError = "Ingresa un correo válido")
            isValid = false
        }
        if (uiState.password.length < 6) {
            uiState = uiState.copy(passwordError = "Mínimo 6 caracteres")
            isValid = false
        }
        if (uiState.password != uiState.confirmPassword) {
            uiState = uiState.copy(confirmPasswordError = "Las contraseñas no coinciden")
            isValid = false
        }
        return isValid
    }

    fun register() {
        if (!validateForm()) return

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try {
                val result = auth.createUserWithEmailAndPassword(uiState.email.trim(), uiState.password).await()
                val user = result.user
                
                if (user != null) {
                    // Guardar datos adicionales en Firestore
                    val userData = hashMapOf(
                        "uid" to user.uid,
                        "name" to uiState.name,
                        "email" to uiState.email,
                        "role" to "USER" // Rol por defecto
                    )
                    db.collection("users").document(user.uid).set(userData).await()
                    uiState = uiState.copy(isLoading = false, isRegisterSuccess = true)
                }
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = e.localizedMessage ?: "Error al registrar"
                )
            }
        }
    }
}
