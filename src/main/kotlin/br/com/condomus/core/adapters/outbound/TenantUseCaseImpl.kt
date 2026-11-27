package br.com.condomus.core.adapters.outbound

import br.com.condomus.core.adapters.inbound.dtos.v1.tenant.TenantReply
import br.com.condomus.core.domain.entities.tenant.TenantModel
import br.com.condomus.core.domain.ports.input.tenant.TenantRequestCommand
import br.com.condomus.core.domain.ports.input.tenant.TenantSchemaService
import br.com.condomus.core.domain.ports.input.tenant.TenantUseCase
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class TenantUseCaseImpl(
    private val tenantRepository: TenantRepository,
    private val tenantSchemaService: TenantSchemaService
) : TenantUseCase {

    override fun create(
        command: TenantRequestCommand
    ): TenantReply {

        val tenantId = java.util.UUID.randomUUID().toString()

        val schemaName =
            "tenant_${tenantId.replace("-", "").take(8)}"

        val tenant =
            TenantModel(
                id = tenantId,
                name = command.name,
                schemaName = schemaName,
                createdAt = LocalDateTime.now(),
                active = true
            )

        tenantRepository.save(tenant)

        tenantSchemaService.create(
            schemaName
        )

        return TenantReply(
            id = tenant.id,
            name = tenant.name
        )
    }

    override fun findAll(): List<TenantReply> =
        tenantRepository.findAll().map { tenant ->
            TenantReply(
                id = tenant.id,
                name = tenant.name
            )
        }
}