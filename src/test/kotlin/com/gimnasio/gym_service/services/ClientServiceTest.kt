package com.gimnasio.gym_service.services

import com.gimnasio.gym_service.mappers.ClientMapper
import com.gimnasio.gym_service.models.entities.Client
import com.gimnasio.gym_service.models.requests.ClientRequest
import com.gimnasio.gym_service.models.responses.ClientResponse
import com.gimnasio.gym_service.repositories.ClientRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.ArgumentMatchers.any
import org.mockito.Mockito.*
import java.time.LocalDateTime

class ClientServiceTest {

    private lateinit var clientRepo: ClientRepository
    private lateinit var mapper: ClientMapper
    private lateinit var service: ClientService

    @BeforeEach
    fun init() {
        clientRepo = mock(ClientRepository::class.java)
        mapper = mock(ClientMapper::class.java)
        service = ClientService(clientRepo, mapper)
    }

    @Test
    fun `SHOULD create client GIVEN valid request`() {
        val req = ClientRequest("Juan", "j@j.com", "099", "1721")
        val savedClient = Client("Juan", "j@j.com", "099", "1721").apply { id = 1L }
        val response = ClientResponse(1L, "Juan", "j@j.com", "099", "1721", LocalDateTime.now())

        `when`(clientRepo.save(any(Client::class.java))).thenReturn(savedClient)
        `when`(mapper.toResponse(savedClient)).thenReturn(response)

        val result = service.create(req)

        assertEquals(1L, result.id)
        assertEquals("Juan", result.name)
    }
}