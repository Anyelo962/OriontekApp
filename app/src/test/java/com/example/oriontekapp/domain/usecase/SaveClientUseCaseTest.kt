package com.example.oriontekapp.domain.usecase

import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.repository.IClientRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SaveClientUseCaseTest {

    private val repository = mockk<IClientRepository>()
    private val useCase = SaveClientUseCase(repository)

    @Test
    fun `invoke calls repository saveClient and returns id`() = runTest {
        val client = Client(id = 0L, name = "Carlos", email = "carlos@test.com")
        coEvery { repository.saveClient(client) } returns 5L

        val result = useCase(client)

        assertEquals(5L, result)
        coVerify { repository.saveClient(client) }
    }
}
