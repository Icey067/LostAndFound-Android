package com.example.cf.data

data class UserProfile(
    val initials: String,
    val name: String,
    val email: String,
    val joinDate: String,
    val itemsLost: Int,
    val itemsFound: Int,
    val itemsReunited: Int
)
