package com.gimnasio.gym_service.services
import com.gimnasio.gym_service.mappers.ClientMapper
import com.gimnasio.gym_service.models.entities.Client
import com.gimnasio.gym_service.models.requests.ClientRequest
import com.gimnasio.gym_service.repositories.ClientRepository
import org.springframework.stereotype.Service

@Service
class ClientService(private val repo: ClientRepository, private val mapper: ClientMapper) {
    fun create(req: ClientRequest) = mapper.toResponse(
        repo.save(Client(req.name, req.email, req.phone, req.ci))
    )
}