package com.example.oriontekapp.domain.usecase

import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.repository.IClientRepository
import io.mockk.coJustRun
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class DeleteClientUseCaseTest {

    private val repository = mockk<IClientRepository>()
    private val useCase = DeleteClientUseCase(repository)

    @Test
    fun `invoke calls repository deleteClient`() = runTest {
        val client = Client(id = 1L, name = "Ana", email = "ana@test.com")
        coJustRun { repository.deleteClient(client) }

        useCase(client)

        coVerify { repository.deleteClient(client) }
    }
}
