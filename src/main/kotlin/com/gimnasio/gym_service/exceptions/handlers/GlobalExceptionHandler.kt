package com.gimnasio.gym_service.exceptions.handlers
import com.gimnasio.gym_service.exceptions.*
import com.gimnasio.gym_service.models.responses.ErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(BusinessValidationException::class)
    fun handleBusiness(ex: BusinessValidationException) =
        ResponseEntity(ErrorResponse(ex.message), HttpStatus.BAD_REQUEST)

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleNotFound(ex: ResourceNotFoundException) =
        ResponseEntity(ErrorResponse(ex.message), HttpStatus.NOT_FOUND)
}