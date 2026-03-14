package com.example.eventosya.ui.screens.admin

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eventosya.data.model.Event
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.util.Date
import java.util.UUID

data class CreateEventUiState(
    val title: String = "",
    val description: String = "",
    val location: String = "",
    val price: String = "",
    val category: String = "",
    val imageUri: Uri? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)

class CreateEventViewModel : ViewModel() {
    var uiState by mutableStateOf(CreateEventUiState())
        private set

    private val db = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance()

    fun onTitleChange(value: String) { uiState = uiState.copy(title = value) }
    fun onDescriptionChange(value: String) { uiState = uiState.copy(description = value) }
    fun onLocationChange(value: String) { uiState = uiState.copy(location = value) }
    fun onPriceChange(value: String) { uiState = uiState.copy(price = value) }
    fun onCategoryChange(value: String) { uiState = uiState.copy(category = value) }
    fun onImageSelected(uri: Uri?) { uiState = uiState.copy(imageUri = uri) }

    fun createEvent() {
        val title = uiState.title.trim()
        val location = uiState.location.trim()
        val price = uiState.price.toDoubleOrNull() ?: 0.0

        if (title.isBlank() || location.isBlank()) {
            uiState = uiState.copy(errorMessage = "Título y Ubicación son obligatorios")
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try {
                var imageUrl: String? = null
                
                // 1. Subir imagen si existe
                uiState.imageUri?.let { uri ->
                    val imageRef = storage.reference.child("events/${UUID.randomUUID()}.jpg")
                    imageRef.putFile(uri).await()
                    imageUrl = imageRef.downloadUrl.await().toString()
                }

                // 2. Guardar evento en Firestore
                val id = UUID.randomUUID().toString()
                val event = Event(
                    id = id,
                    title = title,
                    description = uiState.description.trim(),
                    location = location,
                    price = price,
                    category = uiState.category.trim(),
                    imageUrl = imageUrl,
                    date = Timestamp(Date())
                )
                
                db.collection("events").document(id).set(event).await()
                uiState = uiState.copy(isLoading = false, isSuccess = true)
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false, 
                    errorMessage = e.localizedMessage ?: "Error al crear evento"
                )
            }
        }
    }
}
