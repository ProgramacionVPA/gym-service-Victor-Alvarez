package com.gimnasio.gym_service.models.responses

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDate
import java.time.LocalDateTime

data class MembershipResponse(
    val id: Long?,
    @JsonProperty("client_name") val clientName: String,
    @JsonProperty("type_name") val typeName: String,
    val status: String,
    val price: Double,
    @JsonProperty("start_date") val startDate: LocalDate, // <--- Faltaba esto
    @JsonProperty("end_date") val endDate: LocalDate,
    @JsonProperty("created_at") val createdAt: LocalDateTime
)