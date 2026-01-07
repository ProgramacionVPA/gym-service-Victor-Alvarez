package com.gimnasio.gym_service.models.entities
import jakarta.persistence.*

@Entity
@Table(name = "membership_types")
data class MembershipType(
    val name: String,
    val price: Double,
    @Column(name = "duration_days") val durationDays: Int,
    @Column(name = "is_active") var isActive: Boolean = true
) : BaseEntity()