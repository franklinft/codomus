package br.com.condomus.core.domain.ports.input.resident

import br.com.condomus.core.domain.entities.resident.ResidentModel

interface ResidentUseCase {
    fun findAllByTenantId(tenantId: String): List<ResidentModel>
}
