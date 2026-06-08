package br.com.condomus.core.adapters.outbound.jwt

import br.com.condomus.core.domain.ports.output.JwtTokenUseCase
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthenticationFilter(
    private val jwtTokenUseCase: JwtTokenUseCase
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

        val token = authHeader.replace("Bearer ", "")

        if (!jwtTokenUseCase.validate(token)) {
            response.status = HttpServletResponse.SC_UNAUTHORIZED
            return
        }

        filterChain.doFilter(request, response)
    }
}