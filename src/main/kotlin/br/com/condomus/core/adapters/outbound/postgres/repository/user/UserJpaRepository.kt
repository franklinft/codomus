package br.com.condomus.core.adapters.outbound.postgres.repository.user

import br.com.condomus.core.adapters.outbound.postgres.entity.UserEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface UserJpaRepository : JpaRepository<UserEntity, UUID> {
    fun findUserByEmail(email: String): UserEntity
}