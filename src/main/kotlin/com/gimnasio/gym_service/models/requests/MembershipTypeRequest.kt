package com.gimnasio.gym_service.models.requests
import com.fasterxml.jackson.annotation.JsonProperty

data class MembershipTypeRequest(
    val name: String,
    val price: Double,
    @JsonProperty("duration_days") val durationDays: Int
)