package com.example.oriontekapp.data.repository

import com.example.oriontekapp.data.local.dao.AddressDao
import com.example.oriontekapp.data.local.dao.ClientDao
import com.example.oriontekapp.data.mapper.toDomain
import com.example.oriontekapp.data.mapper.toEntity
import com.example.oriontekapp.domain.model.Address
import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.repository.IClientRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ClientRepositoryImpl @Inject constructor(
    private val clientDao: ClientDao,
    private val addressDao: AddressDao
) : IClientRepository {

    override fun getClients(): Flow<List<Client>> =
        clientDao.getClientsWithAddresses().map { list -> list.map { it.toDomain() } }

    override fun getClient(id: Long): Flow<Client?> =
        clientDao.getClientWithAddresses(id).map { it?.toDomain() }

    override suspend fun saveClient(client: Client): Long = withContext(Dispatchers.IO) {
        if (client.id == 0L) {
            clientDao.insertClient(client.toEntity())
        } else {
            clientDao.updateClient(client.toEntity())
            client.id
        }
    }

    override suspend fun deleteClient(client: Client) = withContext(Dispatchers.IO) {
        clientDao.deleteClient(client.toEntity())
    }

    override suspend fun addAddress(address: Address) = withContext(Dispatchers.IO) {
        addressDao.insertAddress(address.toEntity())
    }

    override suspend fun updateAddress(address: Address) = withContext(Dispatchers.IO) {
        addressDao.updateAddress(address.toEntity())
    }

    override suspend fun deleteAddress(address: Address) = withContext(Dispatchers.IO) {
        addressDao.deleteAddress(address.toEntity())
    }
}
