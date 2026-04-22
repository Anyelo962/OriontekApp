package com.example.oriontekapp.domain.usecase

import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.repository.IClientRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetClientsUseCaseTest {

    private val repository = mockk<IClientRepository>()
    private val useCase = GetClientsUseCase(repository)

    @Test
    fun `invoke returns clients from repository`() = runTest {
        val clients = listOf(
            Client(id = 1L, name = "Ana", email = "ana@test.com"),
            Client(id = 2L, name = "Bob", email = "bob@test.com")
        )
        every { repository.getClients() } returns flowOf(clients)

        val result = useCase().toList().first()

        assertEquals(clients, result)
    }
}
