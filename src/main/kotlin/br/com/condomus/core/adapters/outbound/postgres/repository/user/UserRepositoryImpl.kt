package br.com.condomus.core.adapters.outbound.postgres.repository.user

import br.com.condomus.core.adapters.outbound.postgres.entity.UserEntity
import br.com.condomus.core.domain.entities.account.UserModel
import org.springframework.stereotype.Repository

@Repository
class UserRepositoryImpl(
    private val userRepository: UserJpaRepository
) : UserRepository {

    override fun findByEmail(email: String): UserModel {
        val entity: UserEntity = userRepository.findUserByEmail(email)

        return UserModel(
            email = entity.email,
            password = entity.passwordHash
        )
    }

    override fun findAll(): List<UserModel> {
        return userRepository.findAll().map {
            UserModel(
                email = it.email,
                password = it.passwordHash
            )
        }
    }
}