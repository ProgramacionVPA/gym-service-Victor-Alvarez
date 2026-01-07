package com.gimnasio.gym_service.controllers

import com.gimnasio.gym_service.models.requests.PaymentRequest
import com.gimnasio.gym_service.services.PaymentService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/payments")
class PaymentController(private val service: PaymentService) {

    @PostMapping
    // CORRECCIÓN: Ahora llamamos a 'registerPayment', que es el nombre correcto en el servicio
    fun create(@RequestBody req: PaymentRequest) = ResponseEntity.ok(service.registerPayment(req))
}