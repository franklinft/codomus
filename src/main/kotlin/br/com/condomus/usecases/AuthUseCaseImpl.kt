package br.com.condomus.usecases

import br.com.condomus.core.adapters.inbound.dtos.v1.auth.AuthReply
import br.com.condomus.core.adapters.outbound.postgres.repository.user.UserRepository
import br.com.condomus.core.domain.ports.input.auth.AuthRequestCommand
import br.com.condomus.core.domain.ports.input.auth.RefreshTokenCommand
import br.com.condomus.core.domain.ports.input.auth.AuthUseCase
import br.com.condomus.core.domain.ports.output.auth.JwtTokenUseCase
import org.slf4j.LoggerFactory
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthUseCaseImpl(
    private val userRepository: UserRepository,
    private val jwtTokenUseCase: JwtTokenUseCase,
    private val passwordEncoder: PasswordEncoder
) : AuthUseCase {

    private val logger = LoggerFactory.getLogger(AuthUseCaseImpl::class.java)

    override fun login(
        loginRequestCommand: AuthRequestCommand
    ): AuthReply {

        val user = userRepository.findByEmail(
            loginRequestCommand.email
        ) ?: throw RuntimeException("Usuário ou senha inválidos")

         if (!passwordEncoder.matches(loginRequestCommand.password, user.password)) {
             throw RuntimeException("Usuário ou senha inválidos")
         }

        val token = jwtTokenUseCase.generate(user)
        val refreshToken = jwtTokenUseCase.generateRefreshToken(user)

        return AuthReply(
            accessToken = token,
            expiresIn = 120L,
            refreshToken = refreshToken,
            personId = requireNotNull(user.personId),
            accountId = requireNotNull(user.accountId),
            tenantId = requireNotNull(user.tenantId)
        )
    }

    override fun refresh(
        requestRefreshCommand: RefreshTokenCommand
    ): AuthReply {

        if (
            !jwtTokenUseCase.validate(
                requestRefreshCommand.refreshToken
            )
        ) {
            throw RuntimeException(
                "Refresh token inválido"
            )
        }

        val email =
            jwtTokenUseCase.extractSubject(
                requestRefreshCommand.refreshToken
            )

        val user =
            userRepository.findByEmail(email)
                ?: throw RuntimeException(
                    "Usuário não encontrado"
                )

        return AuthReply(
            accessToken =
                jwtTokenUseCase.generate(user),

            refreshToken =
                jwtTokenUseCase.generateRefreshToken(user),

            expiresIn = 1800,
            personId = requireNotNull(user.personId),
            accountId = requireNotNull(user.accountId),
            tenantId = requireNotNull(user.tenantId)
        )
    }
}