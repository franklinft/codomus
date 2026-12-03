package br.com.condomus.usecases

import br.com.condomus.core.adapters.inbound.dtos.v1.auth.AuthReply
import br.com.condomus.core.adapters.outbound.auth.RefreshTokenHash
import br.com.condomus.core.adapters.outbound.postgres.repository.user.UserRepository
import br.com.condomus.core.adapters.outbound.postgres.entity.RefreshTokenEntity
import br.com.condomus.core.adapters.outbound.postgres.repository.RefreshTokenJpaRepository
import br.com.condomus.core.config.TenantContext
import br.com.condomus.core.domain.ports.input.auth.AuthRequestCommand
import br.com.condomus.core.domain.ports.input.auth.RefreshTokenCommand
import br.com.condomus.core.domain.ports.input.auth.AuthUseCase
import br.com.condomus.core.domain.ports.output.auth.JwtTokenUseCase
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import org.slf4j.LoggerFactory
import org.springframework.transaction.annotation.Transactional
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class AuthUseCaseImpl(
    private val userRepository: UserRepository,
    private val jwtTokenUseCase: JwtTokenUseCase,
    private val passwordEncoder: PasswordEncoder,
    private val refreshTokenRepository: RefreshTokenJpaRepository,
    private val tenantRepository: TenantRepository
) : AuthUseCase {

    private val logger = LoggerFactory.getLogger(AuthUseCaseImpl::class.java)

    override fun login(
        loginRequestCommand: AuthRequestCommand
    ): AuthReply {

        val user = findUserAcrossTenants(loginRequestCommand.email)
            ?: throw RuntimeException("Usuário ou senha inválidos")

         if (!passwordEncoder.matches(loginRequestCommand.password, user.password)) {
             throw RuntimeException("Usuário ou senha inválidos")
         }

        val token = jwtTokenUseCase.generate(user)
        val refreshToken = jwtTokenUseCase.generateRefreshToken(user)
        persistRefreshToken(refreshToken, user.email)
        val tenantActive = isTenantActive(user)

        return AuthReply(
            accessToken = token,
            expiresIn = 120L,
            refreshToken = refreshToken,
            personId = requireNotNull(user.personId),
            accountId = requireNotNull(user.accountId),
            tenantId = requireNotNull(user.tenantId),
            tenantActive = tenantActive
        )
    }

    @Transactional
    override fun refresh(
        requestRefreshCommand: RefreshTokenCommand
    ): AuthReply {

        if (
            !jwtTokenUseCase.validate(
                requestRefreshCommand.refreshToken
            ) ||
            !jwtTokenUseCase.isRefreshToken(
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

        val storedRefreshToken =
            refreshTokenRepository.findByTokenHashForUpdate(
                RefreshTokenHash.hash(requestRefreshCommand.refreshToken)
            )

        if (
            storedRefreshToken == null ||
            storedRefreshToken.email != email ||
            storedRefreshToken.revokedAt != null ||
            !storedRefreshToken.expiresAt.isAfter(LocalDateTime.now())
        ) {
            throw RuntimeException("Refresh token inválido")
        }

        storedRefreshToken.revokedAt = LocalDateTime.now()
        refreshTokenRepository.save(storedRefreshToken)

        val user =
            findUserAcrossTenants(email)
                ?: throw RuntimeException(
                    "Usuário não encontrado"
                )
        val tenantActive = isTenantActive(user)

        val newRefreshToken = jwtTokenUseCase.generateRefreshToken(user)
        persistRefreshToken(newRefreshToken, user.email)

        return AuthReply(
            accessToken =
                jwtTokenUseCase.generate(user),

            refreshToken = newRefreshToken,

            expiresIn = 120L,
            personId = requireNotNull(user.personId),
            accountId = requireNotNull(user.accountId),
            tenantId = requireNotNull(user.tenantId),
            tenantActive = tenantActive
        )
    }

    private fun persistRefreshToken(
        refreshToken: String,
        email: String
    ) {
        refreshTokenRepository.save(
            RefreshTokenEntity(
                tokenHash = RefreshTokenHash.hash(refreshToken),
                email = email,
                expiresAt = LocalDateTime.now().plusDays(7),
                createdAt = LocalDateTime.now()
            )
        )
    }

    private fun findUserAcrossTenants(email: String): br.com.condomus.core.domain.entities.account.UserModel? {
        return try {
            tenantRepository.findAll()
                .asSequence()
                .mapNotNull { tenant ->
                    TenantContext.set(tenant.schemaName)
                    userRepository.findByEmail(email)
                }
                .firstOrNull()
        } finally {
            TenantContext.clear()
        }
    }

    private fun isTenantActive(
        user: br.com.condomus.core.domain.entities.account.UserModel
    ): Boolean =
        user.tenantId?.let { tenantRepository.findById(it)?.active } ?: false
}