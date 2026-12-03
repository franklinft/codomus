package br.com.condomus.core.adapters.outbound

import br.com.condomus.core.adapters.inbound.dtos.v1.tenant.TenantReply
import br.com.condomus.core.domain.entities.tenant.TenantModel
import br.com.condomus.core.domain.ports.input.tenant.TenantRequestCommand
import br.com.condomus.core.domain.ports.input.tenant.TenantSchemaService
import br.com.condomus.core.domain.ports.input.tenant.TenantUseCase
import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.entities.account.UserPermissions
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import org.springframework.stereotype.Service
import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDateTime

@Service
class TenantUseCaseImpl(
    private val tenantRepository: TenantRepository,
    private val tenantSchemaService: TenantSchemaService
) : TenantUseCase {

    private fun createTenant(command: TenantRequestCommand): TenantReply {
        val tenantId = java.util.UUID.randomUUID().toString()

        val schemaName =
            "tenant_${tenantId.replace("-", "")}"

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
            schemaName = schemaName,
            tenantId = tenantId
        )

        return TenantReply(
            id = tenant.id,
            name = tenant.name
        )
    }

    override fun create(
        command: TenantRequestCommand,
        authenticatedUser: UserModel
    ): TenantReply {
        requireGlobalTenantPermission(authenticatedUser)
        return createTenant(command)
    }

    override fun findAll(authenticatedUser: UserModel): List<TenantReply> {
        requireGlobalTenantPermission(authenticatedUser)
        return tenantRepository.findAll().map { tenant ->
            TenantReply(
                id = tenant.id,
                name = tenant.name
            )
        }
    }

    private fun requireGlobalTenantPermission(user: UserModel) {
        if (!UserPermissions.forRole(user.role).contains(UserPermissions.ALL)) {
            throw ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Usuário não possui permissão global para gerenciar tenants"
            )
        }
    }
}