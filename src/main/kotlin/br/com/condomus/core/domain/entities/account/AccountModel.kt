package br.com.condomus.core.domain.entities.account

data class AccountModel(
    val id: Long? = null,
    val name: String,
    val status: AccountStatus
)
