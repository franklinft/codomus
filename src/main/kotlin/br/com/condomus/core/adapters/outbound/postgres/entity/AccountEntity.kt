package br.com.condomus.core.adapters.outbound.postgres.entity

import br.com.condomus.core.domain.entities.account.AccountStatus
import jakarta.persistence.*

@Entity
@Table(name = "accounts")
data class AccountEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    val name: String = "",

    @Enumerated(EnumType.STRING)
    val status: AccountStatus = AccountStatus.ACTIVE

) { }