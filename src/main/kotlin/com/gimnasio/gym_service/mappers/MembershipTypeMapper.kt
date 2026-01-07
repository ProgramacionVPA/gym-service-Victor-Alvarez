package com.gimnasio.gym_service.mappers
import com.gimnasio.gym_service.models.entities.MembershipType
import com.gimnasio.gym_service.models.responses.MembershipTypeResponse
import org.springframework.stereotype.Component

@Component
class MembershipTypeMapper {
    fun toResponse(entity: MembershipType) = MembershipTypeResponse(
        entity.id, entity.name, entity.price, entity.isActive, entity.createdAt
    )
}