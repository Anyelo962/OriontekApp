package com.example.oriontekapp.presentation.clientlist.viewmodel

import com.example.oriontekapp.domain.model.Client

data class ClientListUiState(
    val clients: List<Client> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
