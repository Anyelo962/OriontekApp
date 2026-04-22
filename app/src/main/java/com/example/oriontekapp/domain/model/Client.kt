package com.example.oriontekapp.domain.model

data class Client(
    val id: Long = 0,
    val name: String,
    val email: String,
    val addresses: List<Address> = emptyList()
)
