package com.gimnasio.gym_service.models.entities
import jakarta.persistence.*

@Entity
@Table(name = "clients")
data class Client(
    val name: String,
    val email: String,
    val phone: String,
    val ci: String, // Cédula

    @OneToMany(mappedBy = "client")
    val memberships: List<Membership> = emptyList()
) : BaseEntity()