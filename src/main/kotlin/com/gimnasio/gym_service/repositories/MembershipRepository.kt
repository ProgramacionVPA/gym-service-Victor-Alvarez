package com.gimnasio.gym_service.repositories
import com.gimnasio.gym_service.models.entities.Membership
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface MembershipRepository : JpaRepository<Membership, Long> {
    @Query("SELECT COUNT(m) > 0 FROM Membership m WHERE m.client.id = :clientId AND m.status IN ('ACTIVE', 'SUSPENDED')")
    fun hasActiveMembership(clientId: Long): Boolean

    @Query("SELECT m FROM Membership m WHERE m.endDate BETWEEN :start AND :end AND m.status = 'ACTIVE'")
    fun findExpiringMemberships(start: LocalDate, end: LocalDate): List<Membership>
}