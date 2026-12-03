package br.com.condomus.core.config

import org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider
import org.springframework.stereotype.Component
import java.sql.Connection
import javax.sql.DataSource

@Component
class TenantConnectionProvider(
    private val dataSource: DataSource
) : MultiTenantConnectionProvider<String> {

    override fun getAnyConnection(): Connection =
        dataSource.connection

    override fun releaseAnyConnection(connection: Connection) {
        connection.close()
    }

    override fun getConnection(tenantIdentifier: String): Connection {
        val connection = dataSource.connection
        connection.createStatement().use { statement ->
            statement.execute("SET search_path TO ${quoteSchema(tenantIdentifier)}, public")
        }
        return connection
    }

    override fun releaseConnection(
        tenantIdentifier: String,
        connection: Connection
    ) {
        connection.createStatement().use { statement ->
            statement.execute("SET search_path TO public")
        }
        connection.close()
    }

    override fun supportsAggressiveRelease(): Boolean = false

    override fun isUnwrappableAs(unwrapType: Class<*>): Boolean =
        unwrapType.isAssignableFrom(javaClass) ||
            unwrapType.isAssignableFrom(MultiTenantConnectionProvider::class.java)

    override fun <T : Any?> unwrap(unwrapType: Class<T>): T {
        if (!isUnwrappableAs(unwrapType)) {
            throw IllegalArgumentException(
                "TenantConnectionProvider não pode ser convertido para ${unwrapType.name}"
            )
        }
        @Suppress("UNCHECKED_CAST")
        return this as T
    }

    private fun quoteSchema(schemaName: String): String {
        require(
            schemaName == TenantContext.PUBLIC_SCHEMA ||
                schemaName.matches(SCHEMA_PATTERN)
        ) {
            "Nome de schema de tenant inválido"
        }
        return "\"${schemaName.replace("\"", "\"\"")}\""
    }

    private companion object {
        val SCHEMA_PATTERN = Regex("tenant_[a-f0-9]{8,32}")
    }
}
