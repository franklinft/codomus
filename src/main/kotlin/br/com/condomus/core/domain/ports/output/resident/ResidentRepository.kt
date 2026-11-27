package br.com.condomus.core.domain.ports.output.resident

import br.com.condomus.core.domain.entities.resident.ResidentModel

interface ResidentRepository {
    fun save(resident: ResidentModel): ResidentModel
    fun findById(id: String): ResidentModel?
    fun findAllByTenantId(tenantId: String): List<ResidentModel>
}
