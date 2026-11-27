package br.com.condomus.core.domain.ports.input.account

import br.com.condomus.core.domain.entities.account.AccountModel

interface AccountUseCase {
    fun createAccount(
        requestCommand: AccountRequestCommand,
        channelId: String,
        correlationId: String,
        flowId: String
    ): AccountModel

    fun getAccountList(
        channelId: String,
        correlationId: String,
        flowId: String
    ): List<AccountModel>
}