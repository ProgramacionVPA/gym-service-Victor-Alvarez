package com.gimnasio.gym_service.services

import com.gimnasio.gym_service.exceptions.*
import com.gimnasio.gym_service.mappers.MembershipMapper
import com.gimnasio.gym_service.models.entities.*
import com.gimnasio.gym_service.models.requests.*
import com.gimnasio.gym_service.repositories.*
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate

@Service
class MembershipService(
    private val membershipRepo: MembershipRepository,
    private val clientRepo: ClientRepository,
    private val typeRepo: MembershipTypeRepository,
    private val auditRepo: MembershipAuditRepository,
    private val mapper: MembershipMapper
) {
    @Transactional
    fun createMembership(req: CreateMembershipRequest): com.gimnasio.gym_service.models.responses.MembershipResponse {
        val client = clientRepo.findById(req.clientId)
            .orElseThrow { ResourceNotFoundException("Client not found") }

        if (membershipRepo.hasActiveMembership(client.id))
            throw BusinessValidationException("Client already has an active membership")

        val type = typeRepo.findById(req.typeId)
            .orElseThrow { ResourceNotFoundException("Type not found") }

        if (!type.isActive) throw BusinessValidationException("Membership type is inactive")

        val membership = Membership(client, type, LocalDate.now(), LocalDate.now().plusDays(type.durationDays.toLong()))
        val saved = membershipRepo.save(membership)

        auditRepo.save(MembershipAudit(saved.id, null, "ACTIVE", "Initial"))
        return mapper.toResponse(saved)
    }

    @Transactional
    fun updateStatus(id: Long, req: UpdateStatusRequest) {
        val membership = membershipRepo.findById(id)
            .orElseThrow { ResourceNotFoundException("Membership not found") }

        if (membership.status == "CANCELED") throw BusinessValidationException("Cannot update CANCELED")

        auditRepo.save(MembershipAudit(membership.id, membership.status, req.newStatus, req.reason))
        membership.status = req.newStatus
        membershipRepo.save(membership)
    }

    fun getExpiring(days: Int) = membershipRepo.findExpiringMemberships(LocalDate.now(), LocalDate.now().plusDays(days.toLong()))
        .map { mapper.toResponse(it) }
}