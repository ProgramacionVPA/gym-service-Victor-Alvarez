package com.gimnasio.gym_service.services

import com.gimnasio.gym_service.exceptions.*
import com.gimnasio.gym_service.mappers.PaymentMapper
import com.gimnasio.gym_service.models.entities.Payment
import com.gimnasio.gym_service.models.requests.PaymentRequest
import com.gimnasio.gym_service.models.responses.PaymentResponse
import com.gimnasio.gym_service.repositories.MembershipRepository
import com.gimnasio.gym_service.repositories.PaymentRepository
import org.springframework.stereotype.Service

@Service
class PaymentService(
    private val paymentRepo: PaymentRepository,
    private val membershipRepo: MembershipRepository,
    private val mapper: PaymentMapper
) {
    // CAMBIO DE NOMBRE: de 'register' a 'registerPayment' para que coincida con el test
    fun registerPayment(req: PaymentRequest): PaymentResponse {
        val membership = membershipRepo.findById(req.membershipId)
            .orElseThrow { ResourceNotFoundException("Membership not found") }

        if (membership.status == "CANCELED") {
            throw BusinessValidationException("Cannot pay for CANCELED membership")
        }

        val payment = Payment(req.amount, membership)
        val savedPayment = paymentRepo.save(payment)

        return mapper.toResponse(savedPayment)
    }
}