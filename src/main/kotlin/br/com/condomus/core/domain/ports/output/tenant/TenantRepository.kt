package br.com.condomus.core.domain.ports.output.tenant

import br.com.condomus.core.domain.entities.tenant.TenantModel

interface TenantRepository {

    fun save(
        tenant: TenantModel
    ): TenantModel

    fun findById(
        id: String
    ): TenantModel?

    fun findAll(): List<TenantModel>
}