package com.example.oriontekapp.presentation.clientform.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.usecase.GetClientUseCase
import com.example.oriontekapp.domain.usecase.SaveClientUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ClientFormViewModel @Inject constructor(
    private val getClientUseCase: GetClientUseCase,
    private val saveClientUseCase: SaveClientUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClientFormUiState())
    val uiState: StateFlow<ClientFormUiState> = _uiState.asStateFlow()

    private val emailRegex = Regex("^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}\$")

    fun loadClient(clientId: Long) {
        if (clientId == -1L) return
        viewModelScope.launch {
            val client = getClientUseCase(clientId).first()
            client?.let {
                _uiState.value = _uiState.value.copy(
                    name = it.name,
                    email = it.email,
                    isEditMode = true
                )
            }
        }
    }

    fun onNameChange(value: String) {
        _uiState.value = _uiState.value.copy(name = value, nameError = null)
    }

    fun onEmailChange(value: String) {
        _uiState.value = _uiState.value.copy(email = value, emailError = null)
    }

    fun save(clientId: Long) {
        val state = _uiState.value
        val nameError = if (state.name.isBlank()) "El nombre es requerido" else null
        val emailError = when {
            state.email.isBlank() -> "El email es requerido"
            !emailRegex.matches(state.email) -> "Email inválido"
            else -> null
        }

        if (nameError != null || emailError != null) {
            _uiState.value = state.copy(nameError = nameError, emailError = emailError)
            return
        }

        viewModelScope.launch {
            _uiState.value = state.copy(isSaving = true)
            val id = if (clientId == -1L) 0L else clientId
            saveClientUseCase(Client(id = id, name = state.name.trim(), email = state.email.trim()))
            _uiState.value = _uiState.value.copy(isSaving = false, isSaved = true)
        }
    }
}
