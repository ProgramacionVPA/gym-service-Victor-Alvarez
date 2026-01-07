package com.gimnasio.gym_service.mappers
import com.gimnasio.gym_service.models.entities.Client
import com.gimnasio.gym_service.models.responses.ClientResponse
import org.springframework.stereotype.Component

@Component
class ClientMapper {
    fun toResponse(entity: Client): ClientResponse {
        return ClientResponse(
            id = entity.id,
            name = entity.name,
            email = entity.email,
            phone = entity.phone, // <--- Agregamos mapeo
            ci = entity.ci,
            createdAt = entity.createdAt
        )
    }
}