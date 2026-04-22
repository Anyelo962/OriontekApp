package com.example.oriontekapp.viewmodels.clientform

import com.example.oriontekapp.domain.model.Client
import com.example.oriontekapp.domain.usecase.GetClientUseCase
import com.example.oriontekapp.domain.usecase.SaveClientUseCase
import com.example.oriontekapp.presentation.clientform.viewmodel.ClientFormViewModel
import io.mockk.coEvery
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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ClientFormViewModelTest {

    private val getClientUseCase = mockk<GetClientUseCase>()
    private val saveClientUseCase = mockk<SaveClientUseCase>()
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun viewModel() = ClientFormViewModel(getClientUseCase, saveClientUseCase)

    @Test
    fun `save with blank name sets nameError`() = runTest {
        val vm = viewModel()
        vm.onNameChange("")
        vm.onEmailChange("test@test.com")
        vm.save(-1L)

        assertNotNull(vm.uiState.value.nameError)
    }

    @Test
    fun `save with invalid email sets emailError`() = runTest {
        val vm = viewModel()
        vm.onNameChange("Carlos")
        vm.onEmailChange("not-an-email")
        vm.save(-1L)

        assertNotNull(vm.uiState.value.emailError)
    }

    @Test
    fun `save with valid fields calls saveClientUseCase`() = runTest {
        coEvery { saveClientUseCase(any()) } returns 1L
        val vm = viewModel()
        vm.onNameChange("Carlos")
        vm.onEmailChange("carlos@test.com")
        vm.save(-1L)
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify { saveClientUseCase(any()) }
        assertEquals(true, vm.uiState.value.isSaved)
    }

    @Test
    fun `loadClient in edit mode populates fields`() = runTest {
        val client = Client(id = 3L, name = "Ana", email = "ana@test.com")
        every { getClientUseCase(3L) } returns flowOf(client)

        val vm = viewModel()
        vm.loadClient(3L)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Ana", vm.uiState.value.name)
        assertEquals("ana@test.com", vm.uiState.value.email)
        assertEquals(true, vm.uiState.value.isEditMode)
        assertNull(vm.uiState.value.nameError)
    }
}
