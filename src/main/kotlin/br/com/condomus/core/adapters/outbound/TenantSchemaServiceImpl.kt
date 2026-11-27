package br.com.condomus.core.adapters.outbound

import br.com.condomus.core.domain.ports.input.tenant.TenantSchemaService
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Service

@Service
class TenantSchemaServiceImpl(
    private val jdbcTemplate: JdbcTemplate
) : TenantSchemaService {
    override fun create(schemaName: String) {
        require(schemaName.matches(Regex("tenant_[a-f0-9]{8}"))) {
            "Nome de schema de tenant inválido"
        }

        jdbcTemplate.execute("CREATE SCHEMA IF NOT EXISTS $schemaName")
    }
}
