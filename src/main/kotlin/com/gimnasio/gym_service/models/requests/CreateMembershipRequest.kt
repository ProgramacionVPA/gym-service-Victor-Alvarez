package com.gimnasio.gym_service.models.requests
import com.fasterxml.jackson.annotation.JsonProperty

data class CreateMembershipRequest(
    @JsonProperty("client_id") val clientId: Long,
    @JsonProperty("type_id") val typeId: Long
)