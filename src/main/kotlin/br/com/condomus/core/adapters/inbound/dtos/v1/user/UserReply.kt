package br.com.condomus.core.adapters.inbound.dtos.v1.user

import br.com.condomus.core.domain.entities.account.AccountStatus

data class UserReply(
    val personId: String?,
    val accountId: Long?,
    val tenantId: String?,
    val email: String,
    val name: String?,
    val role: String,
    val permissions: Set<String> = emptySet(),
    val accountStatus: AccountStatus,
    val active: Boolean
)
