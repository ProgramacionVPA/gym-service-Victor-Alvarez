package com.gimnasio.gym_service.services

import com.gimnasio.gym_service.mappers.MembershipTypeMapper
import com.gimnasio.gym_service.models.entities.MembershipType
import com.gimnasio.gym_service.models.requests.MembershipTypeRequest
import com.gimnasio.gym_service.models.responses.MembershipTypeResponse
import com.gimnasio.gym_service.repositories.MembershipTypeRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.ArgumentMatchers.any
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import java.time.LocalDateTime

class MembershipTypeServiceTest {

    private lateinit var repository: MembershipTypeRepository
    private lateinit var mapper: MembershipTypeMapper
    private lateinit var service: MembershipTypeService

    @BeforeEach
    fun init() {
        repository = mock(MembershipTypeRepository::class.java)
        mapper = mock(MembershipTypeMapper::class.java)
        service = MembershipTypeService(repository, mapper)
    }

    @Test
    fun `SHOULD create membership type GIVEN valid request`() {
        val req = MembershipTypeRequest("Gold", 100.0, 30)
        val savedEntity = MembershipType("Gold", 100.0, 30).apply { id = 1L }
        val expectedResponse = MembershipTypeResponse(1L, "Gold", 100.0, true, LocalDateTime.now())

        `when`(repository.save(any(MembershipType::class.java))).thenReturn(savedEntity)
        `when`(mapper.toResponse(savedEntity)).thenReturn(expectedResponse)

        val result = service.create(req)

        assertEquals(1L, result.id)
    }
}