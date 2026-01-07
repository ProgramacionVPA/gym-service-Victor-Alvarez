package com.gimnasio.gym_service.models.responses

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

data class ClientResponse(
    val id: Long,
    val name: String,
    val email: String,
    val phone: String,
    val ci: String,
    @JsonProperty("created_at") val createdAt: LocalDateTime
)