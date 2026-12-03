package br.com.condomus.core.adapters.outbound.auth

import br.com.condomus.core.adapters.outbound.postgres.repository.user.UserRepository
import br.com.condomus.core.config.TenantContext
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import br.com.condomus.core.domain.entities.account.AccountStatus
import br.com.condomus.core.domain.ports.output.auth.JwtTokenUseCase
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthenticationFilter(
    private val jwtTokenUseCase: JwtTokenUseCase,
    private val userRepository: UserRepository,
    private val tenantRepository: TenantRepository
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {

        println("URI: ${request.requestURI}")
        val authHeader = request.getHeader("Authorization")
        println("Authorization: $authHeader")

        if (
            authHeader == null ||
            !authHeader.startsWith("Bearer ")
        ) {
            println("Sem token, continuando...")
            filterChain.doFilter(request, response)
            return
        }

        val token = authHeader.removePrefix("Bearer ")

        if (!jwtTokenUseCase.validate(token)) {
            response.status = HttpServletResponse.SC_UNAUTHORIZED
            return
        }

        val email = jwtTokenUseCase.extractSubject(token)
        val personId = jwtTokenUseCase.extractPersonId(token)
        val accountId = jwtTokenUseCase.extractAccountId(token)
        val tenantId = jwtTokenUseCase.extractTenantId(token)
        val tenant = tenantRepository.findById(tenantId)
        if (tenant == null || !tenant.active) {
            response.status = HttpServletResponse.SC_UNAUTHORIZED
            return
        }

        try {
            TenantContext.set(tenant.schemaName)
            val user = userRepository.findByPersonIdAndAccountId(personId, accountId)

            if (
                user == null ||
                user.email != email ||
                user.tenantId != tenant.id ||
                !user.active ||
                user.accountStatus != AccountStatus.ACTIVE
            ) {
                response.status = HttpServletResponse.SC_UNAUTHORIZED
                return
            }

            val authentication = UsernamePasswordAuthenticationToken(
                user,
                null,
                emptyList()
            )
            SecurityContextHolder.getContext().authentication = authentication
            filterChain.doFilter(request, response)
        } finally {
            TenantContext.clear()
        }
    }
}