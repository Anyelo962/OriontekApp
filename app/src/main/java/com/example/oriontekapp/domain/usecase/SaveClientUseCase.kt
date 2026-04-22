package com.example.oriontekapp.domain.usecase

import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.repository.IClientRepository
import javax.inject.Inject

class SaveClientUseCase @Inject constructor(
    private val repository: IClientRepository
) {
    suspend operator fun invoke(client: Client): Long = repository.saveClient(client)
}
