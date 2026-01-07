package com.gimnasio.gym_service.services

import com.gimnasio.gym_service.exceptions.BusinessValidationException
import com.gimnasio.gym_service.exceptions.ResourceNotFoundException
import com.gimnasio.gym_service.mappers.PaymentMapper
import com.gimnasio.gym_service.models.entities.*
import com.gimnasio.gym_service.models.requests.PaymentRequest
import com.gimnasio.gym_service.models.responses.PaymentResponse
import com.gimnasio.gym_service.repositories.MembershipRepository
import com.gimnasio.gym_service.repositories.PaymentRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.ArgumentMatchers.any
import org.mockito.Mockito.*
import java.time.LocalDateTime
import java.util.Optional

class PaymentServiceTest {

    private lateinit var paymentRepo: PaymentRepository
    private lateinit var membershipRepo: MembershipRepository
    private lateinit var mapper: PaymentMapper
    private lateinit var service: PaymentService

    @BeforeEach
    fun init() {
        paymentRepo = mock(PaymentRepository::class.java)
        membershipRepo = mock(MembershipRepository::class.java)
        mapper = mock(PaymentMapper::class.java)
        service = PaymentService(paymentRepo, membershipRepo, mapper)
    }

    @Test
    fun `SHOULD register payment GIVEN valid membership`() {
        val req = PaymentRequest(1L, 10.0)
        val membership = Membership(mock(Client::class.java), mock(MembershipType::class.java), java.time.LocalDate.now(), java.time.LocalDate.now(), "ACTIVE").apply { id = 1L }
        val savedPayment = Payment(10.0, membership).apply { id = 100L }

        `when`(membershipRepo.findById(1L)).thenReturn(Optional.of(membership))
        `when`(paymentRepo.save(any(Payment::class.java))).thenReturn(savedPayment)
        `when`(mapper.toResponse(savedPayment)).thenReturn(PaymentResponse(100L, 10.0, 1L, LocalDateTime.now()))

        val res = service.registerPayment(req)
        assertEquals(100L, res.id)
    }

    @Test
    fun `SHOULD throw Exception GIVEN canceled membership`() {
        val req = PaymentRequest(1L, 10.0)
        val membership = Membership(mock(Client::class.java), mock(MembershipType::class.java), java.time.LocalDate.now(), java.time.LocalDate.now(), "CANCELED").apply { id = 1L }

        `when`(membershipRepo.findById(1L)).thenReturn(Optional.of(membership))

        assertThrows<BusinessValidationException> {
            service.registerPayment(req)
        }
    }
}