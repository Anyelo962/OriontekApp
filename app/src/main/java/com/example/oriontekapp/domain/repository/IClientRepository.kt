package com.example.oriontekapp.domain.repository

import com.example.oriontekapp.domain.model.Address
import com.example.oriontekapp.domain.model.Client
import kotlinx.coroutines.flow.Flow

interface IClientRepository {
    fun getClients(): Flow<List<Client>>
    fun getClient(id: Long): Flow<Client?>
    suspend fun saveClient(client: Client): Long
    suspend fun deleteClient(client: Client)
    suspend fun addAddress(address: Address)
    suspend fun updateAddress(address: Address)
    suspend fun deleteAddress(address: Address)
}
