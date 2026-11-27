package br.com.condomus.usecases

import br.com.condomus.core.adapters.outbound.postgres.repository.AccountRepository
import br.com.condomus.core.adapters.outbound.postgres.repository.user.UserRepository
import br.com.condomus.core.domain.entities.account.AccountModel
import br.com.condomus.core.domain.entities.account.AccountStatus
import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.ports.input.user.UserRequestCommand
import br.com.condomus.core.domain.ports.input.user.UserUseCase
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class CreateUserUseCaseImpl(
    private val userRepository: UserRepository,
    private val accountRepository: AccountRepository,
    private val tenantRepository: TenantRepository,
    private val passwordEncoder: PasswordEncoder
) : UserUseCase {
    override fun create(command: UserRequestCommand): UserModel {
        require(tenantRepository.findById(command.tenantId) != null) {
            "Tenant não encontrado"
        }

        val account = accountRepository.save(
            AccountModel(
                name = command.accountName,
                status = AccountStatus.ACTIVE
            )
        )

        return userRepository.save(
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
    }

    override fun findAllByTenantId(tenantId: String): List<UserModel> =
        userRepository.findAllByTenantId(tenantId)

    override fun findByTenantIdAndPersonId(
        tenantId: String,
        personId: String
    ): UserModel? =
        userRepository.findByTenantIdAndPersonId(tenantId, personId)
}
