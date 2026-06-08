package br.com.condomus.core.adapters.outbound.postgres.entity

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "users")
data class UserEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @Column(name = "tenant_id", nullable = false)
    val tenantId: UUID? = null,

    @Column(nullable = false, length = 150)
    val name: String = "",

    @Column(nullable = false, length = 255, unique = true)
    val email: String = "",

    @Column(name = "password_hash", nullable = false, length = 255)
    val passwordHash: String = "",

    @Column(nullable = false)
    val active: Boolean = true,

    @Column(name = "created_at")
    val createdAt: LocalDateTime? = null

)