package br.com.condomus.core.domain.ports.input.tenant

import jakarta.validation.constraints.NotBlank

data class TenantRequestCommand(
    @field:NotBlank
    val name: String
)