package com.example.oriontekapp.presentation.clientlist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.usecase.DeleteClientUseCase
import com.example.oriontekapp.domain.usecase.GetClientsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ClientListViewModel @Inject constructor(
    private val getClientsUseCase: GetClientsUseCase,
    private val deleteClientUseCase: DeleteClientUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClientListUiState())
    val uiState: StateFlow<ClientListUiState> = _uiState.asStateFlow()

    init {
        getClientsUseCase()
            .onEach { clients ->
                _uiState.value = ClientListUiState(clients = clients, isLoading = false)
            }
            .catch { e ->
                _uiState.value = ClientListUiState(
                    isLoading = false,
                    errorMessage = e.message
                )
            }
            .launchIn(viewModelScope)
    }

    fun deleteClient(client: Client) {
        viewModelScope.launch {
            deleteClientUseCase(client)
        }
    }
}
