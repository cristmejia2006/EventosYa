package com.example.eventosya.ui.screens.admin

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.eventosya.data.model.Ticket
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query

sealed class TicketsUiState {
    object Loading : TicketsUiState()
    object Empty : TicketsUiState()
    data class Success(val tickets: List<Ticket>) : TicketsUiState()
    data class Error(val message: String) : TicketsUiState()
}

class AdminTicketsViewModel : ViewModel() {
    var uiState by mutableStateOf<TicketsUiState>(TicketsUiState.Loading)
        private set

    private val db = FirebaseFirestore.getInstance()
    private var ticketsListener: ListenerRegistration? = null

    init {
        listenToTickets()
    }

    private fun listenToTickets() {
        uiState = TicketsUiState.Loading
        ticketsListener = db.collection("tickets")
            .orderBy("purchaseDate", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    uiState = TicketsUiState.Error("Error: ${e.localizedMessage}")
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val ticketsList = snapshot.toObjects(Ticket::class.java)
                    uiState = if (ticketsList.isEmpty()) {
                        TicketsUiState.Empty
                    } else {
                        TicketsUiState.Success(ticketsList)
                    }
                }
            }
    }

    override fun onCleared() {
        super.onCleared()
        ticketsListener?.remove()
    }
}
