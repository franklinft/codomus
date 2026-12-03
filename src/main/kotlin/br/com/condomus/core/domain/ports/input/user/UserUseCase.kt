package br.com.condomus.core.domain.ports.input.user

import br.com.condomus.core.domain.entities.account.UserModel

interface UserUseCase {
    fun create(command: UserRequestCommand): UserModel
    fun findAllByTenantId(tenantId: String): List<UserModel>
    fun findByTenantIdAndPersonId(tenantId: String, personId: String): UserModel?
    fun findByTenantIdAndPersonId(
        tenantId: String,
        personId: String,
        authenticatedUser: UserModel
    ): UserModel?
}
