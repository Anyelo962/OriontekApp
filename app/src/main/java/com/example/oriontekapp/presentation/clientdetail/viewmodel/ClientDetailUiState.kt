package com.example.oriontekapp.presentation.clientdetail.viewmodel

import com.example.oriontekapp.domain.model.Address
import com.example.oriontekapp.domain.model.Client

data class ClientDetailUiState(
    val client: Client? = null,
    val isLoading: Boolean = true,
    val showBottomSheet: Boolean = false,
    val bottomSheetAddress: Address? = null,
    val addressToDelete: Address? = null,
    val showDeleteClientDialog: Boolean = false,
    val clientDeleted: Boolean = false
)
