package com.example.composecontact

data class Contact(
    val name: String,
    val surname: String?,
    val familyName: String,
    val imageRes: Int? = null,
    val phone: String,
    val address: String,
    val email: String? = null,
    val isFavourite: Boolean = false
)
