package com.gimnasio.gym_service.repositories

import com.gimnasio.gym_service.models.entities.Client
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ClientRepository : JpaRepository<Client, Long> {
    fun existsByEmail(email: String): Boolean
    fun existsByCi(ci: String): Boolean
}