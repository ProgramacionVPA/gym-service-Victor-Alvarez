package com.gimnasio.gym_service.models.entities
import jakarta.persistence.*

@Entity
@Table(name = "payments")
data class Payment(
    val amount: Double,
    @ManyToOne @JoinColumn(name = "membership_id") val membership: Membership
) : BaseEntity()