package com.example.eventosya.data.model

import com.google.firebase.Timestamp

data class Event(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val date: Timestamp? = null,
    val location: String = "",
    val imageUrl: String? = null,
    val price: Double = 0.0,
    val category: String = ""
)
