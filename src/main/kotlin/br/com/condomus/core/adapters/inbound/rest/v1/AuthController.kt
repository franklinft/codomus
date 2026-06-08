package br.com.condomus.core.adapters.inbound.rest.v1

import br.com.condomus.core.adapters.inbound.dtos.v1.user.UserReply
import br.com.condomus.core.domain.ports.input.AuthUseCase
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/v1/auth/login")
class AuthController(
   private val userUseCase: AuthUseCase
) {
    private val logger: Logger = LoggerFactory.getLogger(AuthController::class.java)

    @GetMapping
    fun getUser(
        @RequestHeader("email", required = true) email: String,
        @RequestHeader("correlationId", required = true) correlationId: String,
        @RequestHeader("flowId", required = true) flowId: String
    ): UserReply {
        logger.info("Received request to get users - correlationId: {}, flowId: {}", correlationId, flowId)
        val user = userUseCase.login(email, correlationId, flowId)

        return UserReply.fromModel(user)
    }
}