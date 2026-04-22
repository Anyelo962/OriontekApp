package com.example.oriontekapp.domain.usecase

import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.repository.IClientRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetClientsUseCase @Inject constructor(
    private val repository: IClientRepository
) {
    operator fun invoke(): Flow<List<Client>> = repository.getClients()
}
