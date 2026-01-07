package com.gimnasio.gym_service.services

import com.gimnasio.gym_service.exceptions.BusinessValidationException
import com.gimnasio.gym_service.mappers.MembershipMapper
import com.gimnasio.gym_service.models.entities.*
import com.gimnasio.gym_service.models.requests.CreateMembershipRequest
import com.gimnasio.gym_service.models.requests.UpdateStatusRequest
import com.gimnasio.gym_service.models.responses.MembershipResponse
import com.gimnasio.gym_service.repositories.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.ArgumentMatchers.any
import org.mockito.Mockito.*
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.Optional

class MembershipServiceTest {

    private lateinit var membershipRepo: MembershipRepository
    private lateinit var clientRepo: ClientRepository
    private lateinit var typeRepo: MembershipTypeRepository
    private lateinit var auditRepo: MembershipAuditRepository
    private lateinit var mapper: MembershipMapper

    // QUITAMOS paymentRepo PORQUE TU SERVICIO NO LO USA EN EL CONSTRUCTOR
    private lateinit var service: MembershipService

    @BeforeEach
    fun init() {
        membershipRepo = mock(MembershipRepository::class.java)
        clientRepo = mock(ClientRepository::class.java)
        typeRepo = mock(MembershipTypeRepository::class.java)
        auditRepo = mock(MembershipAuditRepository::class.java)
        mapper = mock(MembershipMapper::class.java)

        // CORRECCIÓN: Quitamos paymentRepo de aquí. Ahora coincide con tu clase real.
        service = MembershipService(membershipRepo, clientRepo, typeRepo, auditRepo, mapper)
    }

    @Test
    fun `SHOULD create membership GIVEN valid request`() {
        val req = CreateMembershipRequest(1L, 1L)
        val client = Client("Pepe", "a@a.com", "099", "1717").apply { id = 1L }
        val type = MembershipType("Gold", 50.0, 30).apply { id = 1L; isActive = true }
        val savedMembership = Membership(client, type, LocalDate.now(), LocalDate.now()).apply { id = 10L }

        `when`(clientRepo.findById(1L)).thenReturn(Optional.of(client))
        `when`(membershipRepo.hasActiveMembership(1L)).thenReturn(false)
        `when`(typeRepo.findById(1L)).thenReturn(Optional.of(type))
        `when`(membershipRepo.save(any(Membership::class.java))).thenReturn(savedMembership)

        val expectedResponse = MembershipResponse(10L, "Pepe", "Gold", "ACTIVE", 50.0, LocalDate.now(), LocalDate.now(), LocalDateTime.now())
        `when`(mapper.toResponse(savedMembership)).thenReturn(expectedResponse)

        val response = service.createMembership(req)

        assertNotNull(response)
        assertEquals(10L, response.id)
        verify(auditRepo, times(1)).save(any(MembershipAudit::class.java))
    }

    @Test
    fun `SHOULD throw BusinessValidationException GIVEN client with active membership`() {
        val req = CreateMembershipRequest(1L, 1L)
        val client = Client("Pepe", "a@a.com", "099", "1717").apply { id = 1L }

        `when`(clientRepo.findById(1L)).thenReturn(Optional.of(client))
        `when`(membershipRepo.hasActiveMembership(1L)).thenReturn(true)

        val exception = assertThrows<BusinessValidationException> {
            service.createMembership(req)
        }
        assertEquals("Client already has an active membership", exception.message)
    }

    @Test
    fun `SHOULD throw BusinessValidationException GIVEN inactive membership type`() {
        val req = CreateMembershipRequest(1L, 1L)
        val client = Client("Pepe", "a@a.com", "099", "1717").apply { id = 1L }
        val type = MembershipType("Gold", 50.0, 30).apply { id = 1L; isActive = false }

        `when`(clientRepo.findById(1L)).thenReturn(Optional.of(client))
        `when`(membershipRepo.hasActiveMembership(1L)).thenReturn(false)
        `when`(typeRepo.findById(1L)).thenReturn(Optional.of(type))

        val exception = assertThrows<BusinessValidationException> {
            service.createMembership(req)
        }
        assertEquals("Membership type is inactive", exception.message)
    }

    @Test
    fun `SHOULD update status GIVEN valid request`() {
        val id = 1L
        val req = UpdateStatusRequest("SUSPENDED", "Falta de pago")
        val membership = Membership(mock(Client::class.java), mock(MembershipType::class.java), LocalDate.now(), LocalDate.now(), "ACTIVE").apply { this.id = id }

        `when`(membershipRepo.findById(id)).thenReturn(Optional.of(membership))

        service.updateStatus(id, req)

        assertEquals("SUSPENDED", membership.status)
        verify(membershipRepo, times(1)).save(membership)
    }

    @Test
    fun `SHOULD throw Exception GIVEN update on CANCELED membership`() {
        val id = 1L
        val req = UpdateStatusRequest("ACTIVE", "Reactivar")
        val membership = Membership(mock(Client::class.java), mock(MembershipType::class.java), LocalDate.now(), LocalDate.now(), "CANCELED").apply { this.id = id }

        `when`(membershipRepo.findById(id)).thenReturn(Optional.of(membership))

        assertThrows<BusinessValidationException> {
            service.updateStatus(id, req)
        }
    }

    @Test
    fun `SHOULD return expiring memberships GIVEN valid days`() {
        val days = 30
        val start = LocalDate.now()

        val mockClient = mock(Client::class.java)
        val mockType = mock(MembershipType::class.java)
        `when`(mockClient.name).thenReturn("Pepe")
        `when`(mockType.name).thenReturn("Gold")
        `when`(mockType.price).thenReturn(10.0)

        val membership = Membership(mockClient, mockType, start, start, "ACTIVE").apply { id = 1L }
        val list = listOf(membership)

        // CORRECCIÓN VITAL: Agregamos '?: LocalDate.now()' para evitar el error de Mockito
        `when`(membershipRepo.findExpiringMemberships(
            any(LocalDate::class.java) ?: LocalDate.now(),
            any(LocalDate::class.java) ?: LocalDate.now()
        )).thenReturn(list)

        val expectedResponse = MembershipResponse(1L, "Pepe", "Gold", "ACTIVE", 10.0, start, start, LocalDateTime.now())
        `when`(mapper.toResponse(membership)).thenReturn(expectedResponse)

        val result = service.getExpiring(days)

        assertEquals(1, result.size)
    }
}