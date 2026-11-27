package br.com.condomus.core.adapters.outbound.postgres.repository

import br.com.condomus.core.domain.entities.account.AccountModel

interface AccountRepository {
    fun save(accountModel: AccountModel): AccountModel
    fun getList(): List<AccountModel>
}
