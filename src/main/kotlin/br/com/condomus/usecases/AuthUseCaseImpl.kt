package br.com.condomus.usecases

import br.com.condomus.core.adapters.outbound.postgres.repository.user.UserRepository
import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.ports.input.AuthUseCase
import br.com.condomus.core.domain.ports.output.JwtTokenUseCase
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class AuthUseCaseImpl(
    private val userRepository: UserRepository,
    private val jwtTokenUseCase: JwtTokenUseCase
) : AuthUseCase {

    private val logger = LoggerFactory.getLogger(AuthUseCaseImpl::class.java)

    override fun login(
        email: String,
        correlationId: String,
        flowId: String
    ): UserModel {
        val users = userRepository.findAll()

        logger.info("Quantidade de usuários: {}", users.size)
        logger.info("Usuários encontrados: {}", users)

        logger.info("Buscando usuário pelo email: {}", email)

        val user = userRepository.findByEmail(email)

        logger.info("Resultado retornado pelo repository: {}", user)

        val token = jwtTokenUseCase.generate(user)
        logger.info("Token: {}", token)


        return user
            ?: throw RuntimeException("Usuário ou senha inválidos")
    }
}