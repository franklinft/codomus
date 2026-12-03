package br.com.condomus.core.adapters.outbound.auth

import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.ports.output.auth.JwtTokenUseCase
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
            .claim("personId", requireNotNull(user.personId))
            .claim("accountId", requireNotNull(user.accountId))
            .claim("tenantId", requireNotNull(user.tenantId))
            .issuedAt(Date())
            .expiration(
                Date(System.currentTimeMillis() + 1000 * 60 * 2)
                /**    Date(System.currentTimeMillis() + 1000 * 60 * 30)**/
                )
            .signWith(key)
            .compact()
    }

    override fun generateRefreshToken(
        user: UserModel
    ): String {

        val key = Keys.hmacShaKeyFor(
            secret.toByteArray(StandardCharsets.UTF_8)
        )

        return Jwts.builder()
            .subject(user.email)
            .claim("type", REFRESH_TOKEN_TYPE)
            .issuedAt(Date())
            .expiration(
                Date(
                    System.currentTimeMillis() +
                            1000L * 60 * 60 * 24 * 7
                )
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

    override fun isRefreshToken(token: String): Boolean {
        return try {
            claims(token)["type"] == REFRESH_TOKEN_TYPE
        } catch (e: Exception) {
            false
        }
    }

    override fun extractSubject(token: String): String {
        return claims(token).subject
    }

    override fun extractPersonId(token: String): String =
        (claims(token)["personId"].toString())

    override fun extractAccountId(token: String): Long =
        claims(token)["accountId"].toString().toLong()

    override fun extractTenantId(token: String): String =
        claims(token)["tenantId"].toString()

    private fun claims(token: String) =
        Jwts.parser()
            .verifyWith(
                Keys.hmacShaKeyFor(
                    secret.toByteArray(StandardCharsets.UTF_8)
                )
            )
            .build()
            .parseSignedClaims(token)
            .payload

    private companion object {
        const val REFRESH_TOKEN_TYPE = "refresh"
    }
}