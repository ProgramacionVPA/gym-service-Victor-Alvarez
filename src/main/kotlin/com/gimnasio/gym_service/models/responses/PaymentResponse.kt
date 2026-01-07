package com.gimnasio.gym_service.models.responses

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

data class PaymentResponse(
    val id: Long,
    val amount: Double,
    @JsonProperty("membership_id") val membershipId: Long, // <--- Faltaba esto
    @JsonProperty("created_at") val createdAt: LocalDateTime
)