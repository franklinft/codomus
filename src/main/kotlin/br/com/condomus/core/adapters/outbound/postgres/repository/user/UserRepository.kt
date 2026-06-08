package br.com.condomus.core.adapters.outbound.postgres.repository.user

import br.com.condomus.core.domain.entities.account.UserModel

interface UserRepository {
    fun findByEmail(email: String): UserModel
    fun findAll(): List<UserModel>
}