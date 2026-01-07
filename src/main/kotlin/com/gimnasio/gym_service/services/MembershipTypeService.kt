package com.gimnasio.gym_service.services
import com.gimnasio.gym_service.mappers.MembershipTypeMapper
import com.gimnasio.gym_service.models.entities.MembershipType
import com.gimnasio.gym_service.models.requests.MembershipTypeRequest
import com.gimnasio.gym_service.repositories.MembershipTypeRepository
import org.springframework.stereotype.Service

@Service
class MembershipTypeService(private val repo: MembershipTypeRepository, private val mapper: MembershipTypeMapper) {
    fun create(req: MembershipTypeRequest) = mapper.toResponse(
        repo.save(MembershipType(req.name, req.price, req.durationDays))
    )
}