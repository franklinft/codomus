package br.com.condomus.core.domain.ports.input.tenant

import br.com.condomus.core.adapters.inbound.dtos.v1.tenant.TenantReply
import br.com.condomus.core.domain.entities.account.UserModel

interface TenantUseCase {

    fun create(
        command: TenantRequestCommand,
        authenticatedUser: UserModel
    ): TenantReply

    fun findAll(
        authenticatedUser: UserModel
    ): List<TenantReply>

    fun updateStatus(
        tenantId: String,
        command: TenantStatusCommand,
        authenticatedUser: UserModel
    ): TenantReply
}