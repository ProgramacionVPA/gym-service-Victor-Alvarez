package com.gimnasio.gym_service.controllers
import com.gimnasio.gym_service.models.requests.MembershipTypeRequest
import com.gimnasio.gym_service.services.MembershipTypeService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/types")
class MembershipTypeController(private val service: MembershipTypeService) {
    @PostMapping fun create(@RequestBody r: MembershipTypeRequest) = ResponseEntity.ok(service.create(r))
}