package com.gimnasio.gym_service.controllers
import com.gimnasio.gym_service.models.requests.*
import com.gimnasio.gym_service.services.MembershipService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/memberships")
class MembershipController(private val service: MembershipService) {
    @PostMapping fun create(@RequestBody r: CreateMembershipRequest) = ResponseEntity.ok(service.createMembership(r))

    @PatchMapping("/{id}/status")
    fun updateStatus(@PathVariable id: Long, @RequestBody r: UpdateStatusRequest): ResponseEntity<Any> {
        service.updateStatus(id, r)
        return ResponseEntity.ok().build()
    }

    @GetMapping("/expiring") fun getExpiring(@RequestParam days: Int) = ResponseEntity.ok(service.getExpiring(days))
}