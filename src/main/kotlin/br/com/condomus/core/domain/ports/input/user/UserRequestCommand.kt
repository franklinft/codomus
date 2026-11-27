package br.com.condomus.core.domain.ports.input.user

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class UserRequestCommand(
    @field:NotBlank
    val name: String,
    @field:Email
    @field:NotBlank
    val email: String,
    @field:NotBlank
    val password: String,
    val tenantId: String,
    @field:NotBlank
    val accountName: String
)
