package br.com.condomus.core.domain.entities.account


data class UserModel(
    val email: String,
    val password: String,
    val tenantId: String? = null,
    val personId: String? = null,
    val accountId: Long? = null,
    val name: String? = null,
    val role: String = "RESIDENT",
    val accountStatus: AccountStatus = AccountStatus.ACTIVE,
    val active: Boolean = true
)