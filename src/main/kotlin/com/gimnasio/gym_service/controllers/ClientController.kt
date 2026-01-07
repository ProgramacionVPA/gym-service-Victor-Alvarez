package com.gimnasio.gym_service.controllers
import com.gimnasio.gym_service.models.requests.ClientRequest
import com.gimnasio.gym_service.services.ClientService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/clients")
class ClientController(private val service: ClientService) {
    @PostMapping fun create(@RequestBody r: ClientRequest) = ResponseEntity.ok(service.create(r))
}