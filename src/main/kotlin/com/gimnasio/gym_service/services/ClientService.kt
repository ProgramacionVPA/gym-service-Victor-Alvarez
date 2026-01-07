package com.gimnasio.gym_service.services

import com.gimnasio.gym_service.exceptions.BusinessValidationException
import com.gimnasio.gym_service.mappers.ClientMapper
import com.gimnasio.gym_service.models.entities.Client
import com.gimnasio.gym_service.models.requests.ClientRequest
import com.gimnasio.gym_service.models.responses.ClientResponse
import com.gimnasio.gym_service.repositories.ClientRepository
import org.springframework.stereotype.Service

@Service
class ClientService(
    private val repo: ClientRepository,
    private val mapper: ClientMapper
) {

    fun create(req: ClientRequest): ClientResponse {

        // 0. VALIDATE REQUIRED FIELDS (¡Esto evita los vacíos!)
        // Usamos .isNullOrBlank() que detecta null o comillas vacías ""
        if (req.name.isNullOrBlank()) {
            throw BusinessValidationException("Name is required")
        }
        if (req.email.isNullOrBlank()) {
            throw BusinessValidationException("Email is required")
        }
        if (req.ci.isNullOrBlank()) {
            throw BusinessValidationException("Identity Card (CI) is required")
        }

        // 1. VALIDATE DUPLICATES
        if (repo.existsByEmail(req.email)) {
            throw BusinessValidationException("Email ${req.email} is already registered")
        }

        if (repo.existsByCi(req.ci)) {
            throw BusinessValidationException("Identity card ${req.ci} is already registered")
        }

        // 2. SAVE
        val entity = Client(req.name, req.email, req.phone, req.ci)
        val saved = repo.save(entity)

        return mapper.toResponse(saved)
    }
}