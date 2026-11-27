package br.com.condomus.core.adapters.inbound.rest.v1

import br.com.condomus.core.adapters.inbound.dtos.v1.user.UserReply
import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.ports.input.user.UserUseCase
import org.springframework.http.HttpStatus
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/v1/tenants/{tenantId}/users")
class TenantUserController(
    private val userUseCase: UserUseCase
) {
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    fun findAll(
        @PathVariable tenantId: String,
        @AuthenticationPrincipal authenticatedUser: UserModel,
        @RequestHeader("correlationId", required = true) correlationId: String,
        @RequestHeader("flowId", required = true) flowId: String
    ): List<UserReply> {
        if (authenticatedUser.tenantId != tenantId) {
            throw ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Usuário não pertence ao tenant informado"
            )
        }

        return userUseCase.findAllByTenantId(tenantId).map { user ->
            UserReply(
                personId = user.personId,
                accountId = user.accountId,
                tenantId = user.tenantId,
                email = user.email,
                name = user.name,
                role = user.role,
                accountStatus = user.accountStatus,
                active = user.active
            )
        }
    }

    @GetMapping("/{personId}")
    @ResponseStatus(HttpStatus.OK)
    fun findByPersonId(
        @PathVariable tenantId: String,
        @PathVariable personId: String,
        @AuthenticationPrincipal authenticatedUser: UserModel,
        @RequestHeader("correlationId", required = true) correlationId: String,
        @RequestHeader("flowId", required = true) flowId: String
    ): UserReply {
        if (
            authenticatedUser.tenantId != tenantId ||
            authenticatedUser.personId != personId
        ) {
            throw ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Usuário não pertence ao contexto informado"
            )
        }

        val user = userUseCase.findByTenantIdAndPersonId(tenantId, personId)
            ?: throw ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuário não encontrado"
            )

        return UserReply(
            personId = user.personId,
            accountId = user.accountId,
            tenantId = user.tenantId,
            email = user.email,
            name = user.name,
            role = user.role,
            accountStatus = user.accountStatus,
            active = user.active
        )
    }
}
