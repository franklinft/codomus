package br.com.condomus.core.adapters.outbound

import br.com.condomus.core.adapters.inbound.dtos.v1.tenant.TenantReply
import br.com.condomus.core.domain.entities.tenant.TenantModel
import br.com.condomus.core.domain.ports.input.tenant.TenantRequestCommand
import br.com.condomus.core.domain.ports.input.tenant.TenantStatusCommand
import br.com.condomus.core.domain.ports.input.tenant.TenantSchemaService
import br.com.condomus.core.domain.ports.input.tenant.TenantUseCase
import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.entities.account.UserPermissions
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.stereotype.Service
import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDateTime
import java.util.Locale

@Service
class TenantUseCaseImpl(
    private val tenantRepository: TenantRepository,
    private val tenantSchemaService: TenantSchemaService
) : TenantUseCase {

    private fun createTenant(command: TenantRequestCommand): TenantReply {
        val tenantId = java.util.UUID.randomUUID().toString()
        val cnpj = normalizeCnpj(command.cnpj)
        val host = normalizeHost(command.host)

        if (tenantRepository.findAll().any { it.cnpj == cnpj }) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "CNPJ já cadastrado")
        }

        if (tenantRepository.findAll().any { it.host == host }) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Host já cadastrado")
        }

        val schemaName =
            "tenant_${tenantId.replace("-", "")}"

        val tenant =
            TenantModel(
                id = tenantId,
                name = command.name,
                cnpj = cnpj,
                host = host,
                schemaName = schemaName,
                createdAt = LocalDateTime.now(),
                active = true
            )

        try {
            tenantRepository.save(tenant)
        } catch (_: DataIntegrityViolationException) {
            throw ResponseStatusException(
                HttpStatus.CONFLICT,
                "CNPJ ou host já cadastrado"
            )
        }

        tenantSchemaService.create(
            schemaName = schemaName,
            tenantId = tenantId
        )

        return TenantReply(
            id = tenant.id,
            name = tenant.name,
            cnpj = tenant.cnpj,
            host = tenant.host,
            active = tenant.active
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
        return tenantRepository.findAll().map(::toReply)
    }

    override fun updateStatus(
        tenantId: String,
        command: TenantStatusCommand,
        authenticatedUser: UserModel
    ): TenantReply {
        requireGlobalTenantPermission(authenticatedUser)

        val tenant = tenantRepository.findById(tenantId)
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Tenant não encontrada")

        return toReply(
            tenantRepository.save(
                tenant.copy(active = requireNotNull(command.active))
            )
        )
    }

    private fun requireGlobalTenantPermission(user: UserModel) {
        if (!UserPermissions.forRole(user.role).contains(UserPermissions.ALL)) {
            throw ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Usuário não possui permissão global para gerenciar tenants"
            )
        }
    }

    private fun normalizeCnpj(value: String): String {
        val digits = value.filter(Char::isDigit)

        if (
            digits.length != 14 ||
            digits.all { it == digits.first() } ||
            !isValidCnpj(digits)
        ) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "CNPJ inválido")
        }

        return digits
    }

    private fun toReply(tenant: TenantModel) = TenantReply(
        id = tenant.id,
        name = tenant.name,
        cnpj = tenant.cnpj,
        host = tenant.host,
        active = tenant.active
    )

    private fun isValidCnpj(value: String): Boolean {
        fun checkDigit(length: Int): Int {
            var factor = length - 7
            var sum = 0

            for (index in 0 until length) {
                sum += value[index].digitToInt() * factor
                factor = if (factor == 2) 9 else factor - 1
            }

            val remainder = sum % 11
            return if (remainder < 2) 0 else 11 - remainder
        }

        return checkDigit(12) == value[12].digitToInt() &&
            checkDigit(13) == value[13].digitToInt()
    }

    private fun normalizeHost(value: String): String {
        val host = value.trim().lowercase(Locale.ROOT)
        val validHost = Regex(
            "^(?=.{1,253}$)[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?" +
                "(?:\\.[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?)+$"
        ).matches(host)

        if (!validHost) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Host inválido")
        }

        return host
    }
}