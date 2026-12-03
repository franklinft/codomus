package br.com.condomus.core.adapters.outbound.postgres.repository.user

import br.com.condomus.core.domain.entities.account.UserModel

interface UserRepository {
    fun findByEmail(email: String): UserModel?
    fun findByPersonIdAndAccountId(personId: String, accountId: Long): UserModel?
    fun findAllByTenantId(tenantId: String): List<UserModel>
    fun findByTenantIdAndPersonId(tenantId: String, personId: String): UserModel?
    fun findAll(): List<UserModel>
    fun save(user: UserModel): UserModel
}