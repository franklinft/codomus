package br.com.condomus.core.adapters.outbound.jwt

import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.ports.output.JwtTokenUseCase
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import java.nio.charset.StandardCharsets
import java.util.Date

@Component
class JwtTokenImpl(
    @Value("\${jwt.secret}")
    private val secret: String

) : JwtTokenUseCase {

    override fun generate(user: UserModel): String {

        val key = Keys.hmacShaKeyFor(
            secret.toByteArray(StandardCharsets.UTF_8)
        )

        return Jwts.builder()
            .subject(user.email)
            .claim("tenantId", user.tenantId)
            .issuedAt(Date())
            .expiration(
                Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)
            )
            .signWith(key)
            .compact()
    }

    override fun validate(token: String): Boolean {
        return try {

            val key = Keys.hmacShaKeyFor(
                secret.toByteArray(StandardCharsets.UTF_8)
            )

            Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)

            true

        } catch (e: Exception) {
            false
        }
    }

    override fun extractSubject(token: String): String {

        val key = Keys.hmacShaKeyFor(
            secret.toByteArray(StandardCharsets.UTF_8)
        )

        return Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(token)
            .payload
            .subject
    }
}