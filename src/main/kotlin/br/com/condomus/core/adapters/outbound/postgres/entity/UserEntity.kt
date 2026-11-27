package br.com.condomus.core.adapters.outbound.postgres.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(
    name = "users",
    uniqueConstraints = [
        UniqueConstraint(
            name = "uk_users_email",
            columnNames = ["email"]
        )
    ]
)
data class UserEntity(

    @Id
    val id: String? = null,

    @Column(name = "tenant_id", nullable = false)
    val tenantId: String? = null,

    @Column(name = "account_id")
    val accountId: Long? = null,

    @Column(nullable = false, length = 150)
    val name: String = "",

    @Column(nullable = false, length = 255, unique = true)
    val email: String = "",

    @Column(name = "password_hash", nullable = false, length = 255)
    val passwordHash: String = "",

    @Column(nullable = false, length = 50, columnDefinition = "varchar(50) default 'RESIDENT'")
    val role: String = "RESIDENT",

    @Enumerated(EnumType.STRING)
    @Column(
        name = "account_status",
        nullable = false,
        length = 32,
        columnDefinition = "varchar(32) default 'ACTIVE'"
    )
    val accountStatus: br.com.condomus.core.domain.entities.account.AccountStatus =
        br.com.condomus.core.domain.entities.account.AccountStatus.ACTIVE,

    @Column(nullable = false)
    val active: Boolean = true,

    @Column(name = "created_at")
    val createdAt: LocalDateTime? = null

)