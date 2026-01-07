package com.gimnasio.gym_service.models.entities
import jakarta.persistence.*

@Entity
@Table(name = "membership_audits")
data class MembershipAudit(
    @Column(name = "membership_id") val membershipId: Long?,
    @Column(name = "old_status") val oldStatus: String?,
    @Column(name = "new_status") val newStatus: String,
    val reason: String
) : BaseEntity()