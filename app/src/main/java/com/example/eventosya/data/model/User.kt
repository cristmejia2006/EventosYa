package com.example.eventosya.data.model

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "USER", // "ADMIN", "STAFF", "USER"
    val photoUrl: String? = null
)
