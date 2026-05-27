package br.com.condomus.core.adapters.inbound.rest.v1

import br.com.condomus.core.adapters.inbound.dtos.v1.account.AccountReply
import br.com.condomus.core.adapters.inbound.dtos.v1.account.StandardReply
import br.com.condomus.core.domain.entities.account.AccountModel
import br.com.condomus.core.domain.entities.account.AccountRequestCommand
import br.com.condomus.core.domain.ports.input.AccountUseCase
import jakarta.validation.Valid
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.slf4j.Logger
import org.springframework.http.ResponseEntity

@RestController
@RequestMapping("/v1/accounts")
class AccountController(
    private val accountUseCase: AccountUseCase
) {
    private val logger: Logger = LoggerFactory.getLogger(AccountController::class.java)

    @GetMapping
    fun getAccounts(
        @RequestHeader("correlationId", required = true) correlationId: String,
        @RequestHeader("flowId", required = true) flowId: String,
        @RequestHeader("channelId", required = true) channelId: String
    ): ResponseEntity<StandardReply<List<AccountReply>>> {
        logger.info("Received request to get accounts - correlationId: {}, flowId: {}, channelId: {}", correlationId, flowId, channelId)
        val accounts = accountUseCase.getAccountList(
            channelId = channelId,
            correlationId = correlationId,
            flowId = flowId
        )
        val replies = accounts.map { AccountReply.fromModel(it) }

        val responseBody = StandardReply(data = replies)

        return ResponseEntity.ok(responseBody)
    }

    @PostMapping
    fun createAccount(
        @Valid @RequestBody requestCommand: AccountRequestCommand,
        @RequestHeader("correlationId") correlationId: String,
        @RequestHeader("flowId") flowId: String,
        @RequestHeader("channelId") channelId: String
    ): ResponseEntity<StandardReply<Void>> {
        accountUseCase.createAccount(
            requestCommand = requestCommand,
            channelId = channelId,
            flowId = flowId,
            correlationId = correlationId
        )

        return ResponseEntity.status(HttpStatus.CREATED).body(StandardReply())
    }
}
