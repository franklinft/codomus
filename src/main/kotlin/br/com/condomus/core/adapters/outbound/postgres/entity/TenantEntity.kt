package br.com.condomus.core.adapters.outbound.postgres.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "tenants")
class TenantEntity(
    @Id
    val id: String = java.util.UUID.randomUUID().toString(),

    @Column(nullable = false, length = 150)
    val name: String = "",

    @Column(length = 14, unique = true)
    val cnpj: String? = null,

    @Column(length = 253, unique = true)
    val host: String? = null,

    @Column(name = "schema_name", nullable = false, unique = true, length = 63)
    val schemaName: String = "",

    @Column(nullable = false, columnDefinition = "boolean default true")
    val active: Boolean = true,

    @Column(
        name = "created_at",
        nullable = false,
        columnDefinition = "timestamp default CURRENT_TIMESTAMP"
    )
    val createdAt: LocalDateTime = LocalDateTime.now()
)