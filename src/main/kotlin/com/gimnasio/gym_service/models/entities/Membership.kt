package com.gimnasio.gym_service.models.entities
import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "memberships")
data class Membership(
    @ManyToOne @JoinColumn(name = "client_id") val client: Client,
    @ManyToOne @JoinColumn(name = "type_id") val membershipType: MembershipType,
    @Column(name = "start_date") val startDate: LocalDate,
    @Column(name = "end_date") val endDate: LocalDate,
    var status: String = "ACTIVE",
    @OneToMany(mappedBy = "membership") val payments: List<Payment> = emptyList()
) : BaseEntity()