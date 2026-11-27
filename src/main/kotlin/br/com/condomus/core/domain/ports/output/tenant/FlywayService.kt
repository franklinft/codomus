package br.com.condomus.core.domain.ports.output.tenant

interface FlywayService {
    fun migrate(
        schemaName: String
    )
}