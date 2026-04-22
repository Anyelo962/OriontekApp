package com.example.oriontekapp.viewmodels.clientlist

import app.cash.turbine.test
import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.usecase.DeleteClientUseCase
import com.example.oriontekapp.domain.usecase.GetClientsUseCase
import com.example.oriontekapp.presentation.clientlist.viewmodel.ClientListViewModel
import io.mockk.coJustRun
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ClientListViewModelTest {

    private val getClientsUseCase = mockk<GetClientsUseCase>()
    private val deleteClientUseCase = mockk<DeleteClientUseCase>()
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state has loading true`() = runTest {
        val clients = listOf(Client(id = 1L, name = "Ana", email = "ana@test.com"))
        every { getClientsUseCase() } returns flowOf(clients)

        val viewModel = ClientListViewModel(getClientsUseCase, deleteClientUseCase)

        viewModel.uiState.test {
            val initial = awaitItem()
            assertEquals(true, initial.isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `clients are loaded after init`() = runTest {
        val clients = listOf(Client(id = 1L, name = "Ana", email = "ana@test.com"))
        every { getClientsUseCase() } returns flowOf(clients)

        val viewModel = ClientListViewModel(getClientsUseCase, deleteClientUseCase)

        viewModel.uiState.test {
            awaitItem()
            testDispatcher.scheduler.advanceUntilIdle()
            val loaded = awaitItem()
            assertEquals(clients, loaded.clients)
            assertFalse(loaded.isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `deleteClient calls use case`() = runTest {
        val client = Client(id = 1L, name = "Ana", email = "ana@test.com")
        every { getClientsUseCase() } returns flowOf(emptyList())
        coJustRun { deleteClientUseCase(client) }

        val viewModel = ClientListViewModel(getClientsUseCase, deleteClientUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.deleteClient(client)
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify { deleteClientUseCase(client) }
    }
}
