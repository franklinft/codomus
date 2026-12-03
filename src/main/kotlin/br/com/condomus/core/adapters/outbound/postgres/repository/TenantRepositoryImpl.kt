package br.com.condomus.core.adapters.outbound.postgres.repository

import br.com.condomus.core.adapters.outbound.postgres.entity.TenantEntity
import br.com.condomus.core.domain.entities.tenant.TenantModel
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import org.springframework.stereotype.Repository

@Repository
class TenantRepositoryImpl(
    private val repository: TenantJpaRepository
) : TenantRepository {
    override fun save(tenant: TenantModel): TenantModel =
        repository.save(
            TenantEntity(
                id = tenant.id,
                name = tenant.name,
                cnpj = tenant.cnpj,
                host = tenant.host,
                schemaName = tenant.schemaName,
                active = tenant.active,
                createdAt = tenant.createdAt
            )
        ).toModel()

    override fun findById(id: String): TenantModel? =
        repository.findById(id).orElse(null)?.toModel()

    override fun findAll(): List<TenantModel> =
        repository.findAll().map { it.toModel() }

    private fun TenantEntity.toModel() = TenantModel(
        id = id,
        name = name,
        cnpj = cnpj,
        host = host,
        schemaName = schemaName,
        active = active,
        createdAt = createdAt
    )
}
