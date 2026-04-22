package com.example.oriontekapp.presentation.clientdetail.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oriontekapp.domain.model.Address
import com.example.oriontekapp.domain.usecase.DeleteClientUseCase
import com.example.oriontekapp.domain.usecase.GetClientUseCase
import com.example.oriontekapp.domain.usecase.ManageAddressUseCase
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
class ClientDetailViewModel @Inject constructor(
    private val getClientUseCase: GetClientUseCase,
    private val manageAddressUseCase: ManageAddressUseCase,
    private val deleteClientUseCase: DeleteClientUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClientDetailUiState())
    val uiState: StateFlow<ClientDetailUiState> = _uiState.asStateFlow()

    fun loadClient(clientId: Long) {
        getClientUseCase(clientId)
            .onEach { client ->
                _uiState.value = _uiState.value.copy(client = client, isLoading = false)
            }
            .catch {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
            .launchIn(viewModelScope)
    }

    fun openAddAddress() {
        _uiState.value = _uiState.value.copy(showBottomSheet = true, bottomSheetAddress = null)
    }

    fun openEditAddress(address: Address) {
        _uiState.value = _uiState.value.copy(showBottomSheet = true, bottomSheetAddress = address)
    }

    fun dismissBottomSheet() {
        _uiState.value = _uiState.value.copy(showBottomSheet = false, bottomSheetAddress = null)
    }

    fun saveAddress(address: Address) {
        viewModelScope.launch {
            if (address.id == 0L) {
                manageAddressUseCase.add(address)
            } else {
                manageAddressUseCase.update(address)
            }
            dismissBottomSheet()
        }
    }

    fun requestDeleteAddress(address: Address) {
        _uiState.value = _uiState.value.copy(addressToDelete = address)
    }

    fun confirmDeleteAddress() {
        viewModelScope.launch {
            _uiState.value.addressToDelete?.let {
                manageAddressUseCase.delete(it)
            }
            _uiState.value = _uiState.value.copy(addressToDelete = null)
        }
    }

    fun dismissDeleteAddress() {
        _uiState.value = _uiState.value.copy(addressToDelete = null)
    }

    fun requestDeleteClient() {
        _uiState.value = _uiState.value.copy(showDeleteClientDialog = true)
    }

    fun dismissDeleteClient() {
        _uiState.value = _uiState.value.copy(showDeleteClientDialog = false)
    }

    fun confirmDeleteClient() {
        viewModelScope.launch {
            _uiState.value.client?.let { deleteClientUseCase(it) }
            _uiState.value = _uiState.value.copy(showDeleteClientDialog = false, clientDeleted = true)
        }
    }
}
