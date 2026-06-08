package br.com.condomus.core.adapters.inbound.rest.v1

import br.com.condomus.core.adapters.inbound.dtos.v1.auth.AuthReply
import br.com.condomus.core.domain.ports.input.AuthUseCase
import br.com.condomus.core.domain.ports.input.AuthRequestCommand
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/v1/auth")
class AuthController(
   private val authUseCase: AuthUseCase
) {
    private val logger: Logger = LoggerFactory.getLogger(AuthController::class.java)

//    @GetMapping
//    fun getUser(
//        @RequestHeader("email", required = true) email: String,
//        @RequestHeader("correlationId", required = true) correlationId: String,
//        @RequestHeader("flowId", required = true) flowId: String
//    ): TokenReply {
//        logger.info("Received request to get users - correlationId: {}, flowId: {}", correlationId, flowId)
//        val user = authUseCase.login(email, correlationId, flowId)
//        return UserReply.fromModel(user)
//    }

    @PostMapping("/token")
    fun generateToken(
        @RequestBody request: AuthRequestCommand
    ): AuthReply {

        return authUseCase.login(
            AuthRequestCommand(
                email = request.email,
                password = request.password
            )
        )
    }
}