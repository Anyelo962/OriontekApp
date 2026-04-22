package com.example.oriontekapp.viewmodels.clientdetail

import com.example.oriontekapp.domain.model.Address
import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.usecase.DeleteClientUseCase
import com.example.oriontekapp.domain.usecase.GetClientUseCase
import com.example.oriontekapp.domain.usecase.ManageAddressUseCase
import com.example.oriontekapp.presentation.clientdetail.viewmodel.ClientDetailViewModel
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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ClientDetailViewModelTest {

    private val getClientUseCase = mockk<GetClientUseCase>()
    private val manageAddressUseCase = mockk<ManageAddressUseCase>()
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

    private val address = Address(id = 1L, clientId = 1L, street = "Calle 1", city = "SD", country = "RD")
    private val client = Client(id = 1L, name = "Ana", email = "ana@test.com", addresses = listOf(address))

    private fun viewModel() = ClientDetailViewModel(getClientUseCase, manageAddressUseCase, deleteClientUseCase)

    @Test
    fun `loadClient populates client state`() = runTest {
        every { getClientUseCase(1L) } returns flowOf(client)
        val vm = viewModel()
        vm.loadClient(1L)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(client, vm.uiState.value.client)
        assertFalse(vm.uiState.value.isLoading)
    }

    @Test
    fun `openAddAddress sets showBottomSheet true and no initial address`() = runTest {
        every { getClientUseCase(1L) } returns flowOf(client)
        val vm = viewModel()
        vm.loadClient(1L)
        testDispatcher.scheduler.advanceUntilIdle()

        vm.openAddAddress()

        assertTrue(vm.uiState.value.showBottomSheet)
        assertNull(vm.uiState.value.bottomSheetAddress)
    }

    @Test
    fun `openEditAddress sets bottomSheetAddress`() = runTest {
        every { getClientUseCase(1L) } returns flowOf(client)
        val vm = viewModel()
        vm.loadClient(1L)
        testDispatcher.scheduler.advanceUntilIdle()

        vm.openEditAddress(address)

        assertTrue(vm.uiState.value.showBottomSheet)
        assertEquals(address, vm.uiState.value.bottomSheetAddress)
    }

    @Test
    fun `saveAddress with id 0 calls add`() = runTest {
        every { getClientUseCase(1L) } returns flowOf(client)
        coJustRun { manageAddressUseCase.add(any()) }
        val vm = viewModel()
        vm.loadClient(1L)
        testDispatcher.scheduler.advanceUntilIdle()

        val newAddress = Address(id = 0L, clientId = 1L, street = "Calle Nueva", city = "SD", country = "RD")
        vm.saveAddress(newAddress)
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify { manageAddressUseCase.add(newAddress) }
        assertFalse(vm.uiState.value.showBottomSheet)
    }

    @Test
    fun `saveAddress with id gt 0 calls update`() = runTest {
        every { getClientUseCase(1L) } returns flowOf(client)
        coJustRun { manageAddressUseCase.update(any()) }
        val vm = viewModel()
        vm.loadClient(1L)
        testDispatcher.scheduler.advanceUntilIdle()

        vm.saveAddress(address)
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify { manageAddressUseCase.update(address) }
    }

    @Test
    fun `confirmDeleteAddress calls delete and clears addressToDelete`() = runTest {
        every { getClientUseCase(1L) } returns flowOf(client)
        coJustRun { manageAddressUseCase.delete(any()) }
        val vm = viewModel()
        vm.loadClient(1L)
        testDispatcher.scheduler.advanceUntilIdle()

        vm.requestDeleteAddress(address)
        assertNotNull(vm.uiState.value.addressToDelete)

        vm.confirmDeleteAddress()
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify { manageAddressUseCase.delete(address) }
        assertNull(vm.uiState.value.addressToDelete)
    }

    @Test
    fun `requestDeleteClient sets showDeleteClientDialog true`() = runTest {
        every { getClientUseCase(1L) } returns flowOf(client)
        val vm = viewModel()
        vm.loadClient(1L)
        testDispatcher.scheduler.advanceUntilIdle()

        vm.requestDeleteClient()

        assertTrue(vm.uiState.value.showDeleteClientDialog)
    }

    @Test
    fun `confirmDeleteClient calls deleteClientUseCase and sets clientDeleted`() = runTest {
        every { getClientUseCase(1L) } returns flowOf(client)
        coJustRun { deleteClientUseCase(any()) }
        val vm = viewModel()
        vm.loadClient(1L)
        testDispatcher.scheduler.advanceUntilIdle()

        vm.confirmDeleteClient()
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify { deleteClientUseCase(client) }
        assertTrue(vm.uiState.value.clientDeleted)
        assertFalse(vm.uiState.value.showDeleteClientDialog)
    }

    @Test
    fun `dismissDeleteClient clears showDeleteClientDialog`() = runTest {
        every { getClientUseCase(1L) } returns flowOf(client)
        val vm = viewModel()
        vm.loadClient(1L)
        testDispatcher.scheduler.advanceUntilIdle()

        vm.requestDeleteClient()
        vm.dismissDeleteClient()

        assertFalse(vm.uiState.value.showDeleteClientDialog)
    }
}
