package com.gimnasio.gym_service.repositories
import com.gimnasio.gym_service.models.entities.MembershipType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface MembershipTypeRepository : JpaRepository<MembershipType, Long>