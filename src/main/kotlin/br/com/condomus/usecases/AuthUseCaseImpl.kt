package br.com.condomus.usecases

import br.com.condomus.core.adapters.inbound.dtos.v1.auth.AuthReply
import br.com.condomus.core.adapters.outbound.postgres.repository.user.UserRepository
import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.ports.input.AuthRequestCommand
import br.com.condomus.core.domain.ports.input.AuthUseCase
import br.com.condomus.core.domain.ports.output.JwtTokenUseCase
import org.slf4j.LoggerFactory
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service

@Service
class AuthUseCaseImpl(
    private val userRepository: UserRepository,
    private val jwtTokenUseCase: JwtTokenUseCase
) : AuthUseCase {

    private val logger = LoggerFactory.getLogger(AuthUseCaseImpl::class.java)

    override fun login(
        loginRequestCommand: AuthRequestCommand
    ): AuthReply {

        val user = userRepository.findByEmail(
            loginRequestCommand.email
        ) ?: throw RuntimeException("Usuário ou senha inválidos")

        // Validar senha aqui
        // if (!passwordEncoder.matches(loginRequestCommand.password, user.password)) {
        //     throw RuntimeException("Usuário ou senha inválidos")
        // }

        val token = jwtTokenUseCase.generate(user)

        return AuthReply(
            accessToken = token,
            expiresIn = 86400
        )
    }
}