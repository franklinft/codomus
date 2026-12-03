package br.com.condomus.core.domain.ports.input.tenant

import jakarta.validation.constraints.NotNull

data class TenantStatusCommand(
    @field:NotNull
    val active: Boolean?
)
