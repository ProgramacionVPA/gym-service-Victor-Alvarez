package com.gimnasio.gym_service.models.requests
import com.fasterxml.jackson.annotation.JsonProperty

data class UpdateStatusRequest(
    @JsonProperty("new_status") val newStatus: String,
    val reason: String
)