package com.example.oriontekapp.presentation.clientform.viewmodel

data class ClientFormUiState(
    val name: String = "",
    val email: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val isSaving: Boolean = false,
    val isEditMode: Boolean = false,
    val isSaved: Boolean = false
)
