package br.com.condomus.core.adapters.inbound.dtos.v1.account

import br.com.condomus.core.domain.entities.account.AccountModel

data class AccountReply(
    val name: String,
    val status: String
) {
    companion object {
        fun fromModel(model: AccountModel) = AccountReply(
            name = model.name,
            status = model.status.name
        )
    }
}
