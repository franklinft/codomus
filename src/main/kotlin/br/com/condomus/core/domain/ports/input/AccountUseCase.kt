package br.com.condomus.core.domain.ports.input

import br.com.condomus.core.domain.entities.account.AccountModel
import br.com.condomus.core.domain.entities.account.AccountRequestCommand

interface AccountUseCase {
    fun createAccount(
        requestCommand: AccountRequestCommand,
        channelId: String,
        correlationId: String,
        flowId: String
    )

    fun getAccountList(
        channelId: String,
        correlationId: String,
        flowId: String
    ): List<AccountModel>
}