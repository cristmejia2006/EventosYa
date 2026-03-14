package com.example.eventosya.ui.screens.admin

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.eventosya.data.model.Event
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

sealed class AdminHomeUiState {
    object Loading : AdminHomeUiState()
    data class Success(val events: List<Event>) : AdminHomeUiState()
    data class Error(val message: String) : AdminHomeUiState()
    object Empty : AdminHomeUiState()
}

class AdminHomeViewModel : ViewModel() {
    var uiState by mutableStateOf<AdminHomeUiState>(AdminHomeUiState.Loading)
        private set

    private val db = FirebaseFirestore.getInstance()
    private var eventsListener: ListenerRegistration? = null

    init {
        listenToEvents()
    }

    private fun listenToEvents() {
        uiState = AdminHomeUiState.Loading
        eventsListener = db.collection("events")
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    uiState = AdminHomeUiState.Error("Error: ${e.localizedMessage}")
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val events = snapshot.toObjects(Event::class.java)
                    uiState = if (events.isEmpty()) {
                        AdminHomeUiState.Empty
                    } else {
                        AdminHomeUiState.Success(events)
                    }
                }
            }
    }

    fun deleteEvent(eventId: String) {
        db.collection("events").document(eventId).delete()
    }

    override fun onCleared() {
        super.onCleared()
        eventsListener?.remove()
    }
}
