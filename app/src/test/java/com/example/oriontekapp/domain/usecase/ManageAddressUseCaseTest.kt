package com.example.oriontekapp.domain.usecase

import com.example.oriontekapp.domain.model.Address
import com.example.oriontekapp.domain.repository.IClientRepository
import io.mockk.coJustRun
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class ManageAddressUseCaseTest {

    private val repository = mockk<IClientRepository>()
    private val useCase = ManageAddressUseCase(repository)

    private val address = Address(id = 1L, clientId = 1L, street = "Calle 1", city = "Santo Domingo", country = "RD")

    @Test
    fun `add calls repository addAddress`() = runTest {
        coJustRun { repository.addAddress(address) }
        useCase.add(address)
        coVerify { repository.addAddress(address) }
    }

    @Test
    fun `update calls repository updateAddress`() = runTest {
        coJustRun { repository.updateAddress(address) }
        useCase.update(address)
        coVerify { repository.updateAddress(address) }
    }

    @Test
    fun `delete calls repository deleteAddress`() = runTest {
        coJustRun { repository.deleteAddress(address) }
        useCase.delete(address)
        coVerify { repository.deleteAddress(address) }
    }
}
