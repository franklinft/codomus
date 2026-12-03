package br.com.condomus.usecases

import br.com.condomus.core.adapters.outbound.postgres.repository.AccountRepository
import br.com.condomus.core.adapters.outbound.postgres.repository.user.UserRepository
import br.com.condomus.core.config.TenantContext
import br.com.condomus.core.domain.entities.account.AccountModel
import br.com.condomus.core.domain.entities.account.AccountStatus
import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.ports.input.user.UserRequestCommand
import br.com.condomus.core.domain.ports.input.user.UserUseCase
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class CreateUserUseCaseImpl(
    private val userRepository: UserRepository,
    private val accountRepository: AccountRepository,
    private val tenantRepository: TenantRepository,
    private val passwordEncoder: PasswordEncoder
) : UserUseCase {
    override fun create(command: UserRequestCommand): UserModel {
        val tenant = tenantRepository.findById(command.tenantId)
        require(tenant != null) {
            "Tenant não encontrado"
        }

        return try {
            TenantContext.set(tenant.schemaName)
            val account = accountRepository.save(
                AccountModel(
                    name = command.accountName,
                    status = AccountStatus.ACTIVE
                )
            )

            userRepository.save(
                UserModel(
                    email = command.email,
                    password = passwordEncoder.encode(command.password),
                    tenantId = command.tenantId,
                    accountId = account.id,
                    name = command.name,
                    role = "RESIDENT",
                    accountStatus = account.status
                )
            )
        } finally {
            TenantContext.clear()
        }
    }

    override fun findAllByTenantId(tenantId: String): List<UserModel> =
        userRepository.findAllByTenantId(tenantId)

    override fun findByTenantIdAndPersonId(
        tenantId: String,
        personId: String
    ): UserModel? =
        userRepository.findByTenantIdAndPersonId(tenantId, personId)

    override fun findByTenantIdAndPersonId(
        tenantId: String,
        personId: String,
        authenticatedUser: UserModel
    ): UserModel? {
        if (authenticatedUser.tenantId != tenantId) {
            throw ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Usuário não pertence ao tenant informado"
            )
        }
        if (
            authenticatedUser.personId != personId &&
            !authenticatedUser.role.equals("ADMIN", ignoreCase = true)
        ) {
            throw ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Usuário não possui permissão para consultar este perfil"
            )
        }

        return findByTenantIdAndPersonId(tenantId, personId)
    }
}
