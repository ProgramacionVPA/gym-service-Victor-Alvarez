package com.gimnasio.gym_service.repositories
import com.gimnasio.gym_service.models.entities.Payment
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PaymentRepository : JpaRepository<Payment, Long>