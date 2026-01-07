package com.gimnasio.gym_service.models.requests
import com.fasterxml.jackson.annotation.JsonProperty

data class PaymentRequest(
    @JsonProperty("membership_id") val membershipId: Long,
    val amount: Double
)