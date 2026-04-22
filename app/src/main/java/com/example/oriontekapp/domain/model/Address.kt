package com.example.oriontekapp.domain.model

data class Address(
    val id: Long = 0,
    val clientId: Long,
    val street: String,
    val city: String,
    val country: String
)
