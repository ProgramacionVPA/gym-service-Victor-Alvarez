package com.gimnasio.gym_service.mappers
import com.gimnasio.gym_service.models.entities.Membership
import com.gimnasio.gym_service.models.responses.MembershipResponse
import org.springframework.stereotype.Component

@Component
class MembershipMapper {
    fun toResponse(entity: Membership): MembershipResponse {
        return MembershipResponse(
            id = entity.id,
            clientName = entity.client.name,
            typeName = entity.membershipType.name,
            status = entity.status,
            price = entity.membershipType.price, // <--- Agregamos mapeo
            startDate = entity.startDate,        // <--- Agregamos mapeo
            endDate = entity.endDate,
            createdAt = entity.createdAt
        )
    }
}