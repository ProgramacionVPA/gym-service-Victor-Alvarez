package com.gimnasio.gym_service.mappers
import com.gimnasio.gym_service.models.entities.Payment
import com.gimnasio.gym_service.models.responses.PaymentResponse
import org.springframework.stereotype.Component

@Component
class PaymentMapper {
    fun toResponse(entity: Payment): PaymentResponse {
        return PaymentResponse(
            id = entity.id,
            amount = entity.amount,
            membershipId = entity.membership.id, // <--- Agregamos mapeo
            createdAt = entity.createdAt
        )
    }
}