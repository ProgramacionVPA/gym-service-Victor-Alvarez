package com.gimnasio.gym_service.models.responses
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

data class MembershipTypeResponse(
    val id: Long,
    val name: String,
    val price: Double,
    @JsonProperty("is_active") val isActive: Boolean,
    @JsonProperty("created_at") val createdAt: LocalDateTime
)