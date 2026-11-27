package br.com.condomus.usecases

import br.com.condomus.core.adapters.outbound.postgres.repository.AccountRepository
import br.com.condomus.core.domain.entities.account.AccountModel
import br.com.condomus.core.domain.ports.input.account.AccountRequestCommand
import br.com.condomus.core.domain.entities.account.AccountStatus
import br.com.condomus.core.domain.ports.input.account.AccountUseCase
import org.springframework.stereotype.Service

@Service
class CreateAccountUseCaseImpl(
    private val accountRepository: AccountRepository
) : AccountUseCase {

    override fun createAccount(
        requestCommand: AccountRequestCommand,
        channelId: String,
        correlationId: String,
        flowId: String
        ): AccountModel {

        val account = AccountModel(
            name = requestCommand.name,
            status = AccountStatus.fromString(requestCommand.status.toString())
        )
        return accountRepository.save(account)
    }

    override fun getAccountList(
        channelId: String,
        correlationId: String,
        flowId: String
    ): List<AccountModel> {
        return accountRepository.getList()
    }
}
