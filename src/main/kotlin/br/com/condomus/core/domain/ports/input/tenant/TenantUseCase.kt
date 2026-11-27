package br.com.condomus.core.domain.ports.input.tenant

import br.com.condomus.core.adapters.inbound.dtos.v1.tenant.TenantReply

interface TenantUseCase {

    fun create(
        command: TenantRequestCommand
    ): TenantReply

    fun findAll(): List<TenantReply>
}