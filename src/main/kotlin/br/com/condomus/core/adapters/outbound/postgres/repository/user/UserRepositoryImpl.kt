package br.com.condomus.core.adapters.outbound.postgres.repository.user

import br.com.condomus.core.adapters.outbound.postgres.entity.UserEntity
import br.com.condomus.core.domain.entities.account.UserModel
import org.springframework.stereotype.Repository

@Repository
class UserRepositoryImpl(
    private val userRepository: UserJpaRepository
) : UserRepository {

    override fun findByEmail(email: String): UserModel {
        val user: UserEntity = userRepository.findUserByEmail(email)

        return UserModel(
            email = user.email,
            password = user.passwordHash,
            tenantId = user.tenantId,
            personId = user.id,
            accountId = user.accountId,
            name = user.name,
            role = user.role,
            accountStatus = user.accountStatus,
            active = user.active
        )
    }

    override fun findByPersonIdAndAccountId(
        personId: String,
        accountId: Long
    ): UserModel? {
        return userRepository.findByIdAndAccountId(personId, accountId)?.let {
            UserModel(
                email = it.email,
                password = it.passwordHash,
                tenantId = it.tenantId,
                personId = it.id,
                accountId = it.accountId,
                name = it.name,
                role = it.role,
                accountStatus = it.accountStatus,
                active = it.active
            )
        }
    }

    override fun findAllByTenantId(tenantId: String): List<UserModel> =
        userRepository.findAllByTenantId(tenantId).map {
            UserModel(
                email = it.email,
                password = it.passwordHash,
                tenantId = it.tenantId,
                personId = it.id,
                accountId = it.accountId,
                name = it.name,
                role = it.role,
                accountStatus = it.accountStatus,
                active = it.active
            )
        }

    override fun findByTenantIdAndPersonId(
        tenantId: String,
        personId: String
    ): UserModel? {
        return userRepository.findByTenantIdAndId(tenantId, personId)?.let {
            UserModel(
                email = it.email,
                password = it.passwordHash,
                tenantId = it.tenantId,
                personId = it.id,
                accountId = it.accountId,
                name = it.name,
                role = it.role,
                accountStatus = it.accountStatus,
                active = it.active
            )
        }
    }

    override fun findAll(): List<UserModel> {
        return userRepository.findAll().map {
            UserModel(
                email = it.email,
                password = it.passwordHash,
                tenantId = it.tenantId,
                personId = it.id,
                accountId = it.accountId,
                name = it.name,
                role = it.role,
                accountStatus = it.accountStatus,
                active = it.active
            )
        }
    }

    override fun save(user: UserModel): UserModel {
        val saved = userRepository.save(
            UserEntity(
                id = user.personId ?: java.util.UUID.randomUUID().toString(),
                tenantId = requireNotNull(user.tenantId),
                accountId = user.accountId,
                name = requireNotNull(user.name),
                email = user.email,
                passwordHash = user.password,
                role = user.role,
                accountStatus = user.accountStatus,
                active = user.active
            )
        )

        return UserModel(
            email = saved.email,
            password = saved.passwordHash,
            tenantId = saved.tenantId,
            personId = saved.id,
            accountId = saved.accountId,
            name = saved.name,
            role = saved.role,
            accountStatus = saved.accountStatus,
            active = saved.active
        )
    }
}