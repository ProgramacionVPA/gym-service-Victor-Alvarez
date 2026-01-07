package com.gimnasio.gym_service.models.requests
import com.fasterxml.jackson.annotation.JsonProperty

data class ClientRequest(
    val name: String,
    val email: String,
    val phone: String,
    val ci: String
)