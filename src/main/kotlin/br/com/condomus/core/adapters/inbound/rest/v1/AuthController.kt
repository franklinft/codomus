package br.com.condomus.core.adapters.inbound.rest.v1

import br.com.condomus.core.adapters.inbound.dtos.v1.auth.AuthReply
import br.com.condomus.core.domain.ports.input.auth.AuthUseCase
import br.com.condomus.core.domain.ports.input.auth.AuthRequestCommand
import br.com.condomus.core.domain.ports.input.auth.RefreshTokenCommand
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/v1/auth")
class AuthController(
   private val authUseCase: AuthUseCase
) {
    private val logger: Logger = LoggerFactory.getLogger(AuthController::class.java)

    @PostMapping("/token")
    fun generateToken(
        @RequestBody request: AuthRequestCommand,
        @RequestHeader("correlationId", required = true) correlationId: String,
        @RequestHeader("flowId", required = true) flowId: String
    ): AuthReply {
        logger.info(
            "Received request to post auth/token - correlationId: {}, flowId: {}",
            correlationId,
            flowId
        )
        return authUseCase.login(
            AuthRequestCommand(
                email = request.email,
                password = request.password
            )
        )
    }

    @PostMapping("/refresh")
    fun refresh(
        @RequestBody request: RefreshTokenCommand,
        @RequestHeader("correlationId", required = true) correlationId: String,
        @RequestHeader("flowId", required = true) flowId: String
    ): AuthReply {
        logger.info(
            "Received request to post auth/refresh - correlationId: {}, flowId: {}",
            correlationId,
            flowId
        )

        return authUseCase.refresh(
            RefreshTokenCommand(
                refreshToken = request.refreshToken
            )
        )
    }
}