package com.example.oriontekapp.domain.usecase

import com.example.oriontekapp.domain.model.Address
import com.example.oriontekapp.domain.repository.IClientRepository
import javax.inject.Inject

class ManageAddressUseCase @Inject constructor(
    private val repository: IClientRepository
) {
    suspend fun add(address: Address) = repository.addAddress(address)
    suspend fun update(address: Address) = repository.updateAddress(address)
    suspend fun delete(address: Address) = repository.deleteAddress(address)
}
