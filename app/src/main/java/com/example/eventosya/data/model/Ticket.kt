package com.example.eventosya.data.model

import com.google.firebase.Timestamp

data class Ticket(
    val id: String = "",
    val eventId: String = "",
    val eventTitle: String = "",
    val userId: String = "",
    val userEmail: String = "",
    val purchaseDate: Timestamp? = null,
    val status: String = "VALID", // "VALID", "USED", "CANCELLED"
    val price: Double = 0.0
)
