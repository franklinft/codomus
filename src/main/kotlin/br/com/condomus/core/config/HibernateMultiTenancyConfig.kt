package br.com.condomus.core.config

import org.hibernate.cfg.AvailableSettings
import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer
import org.springframework.context.annotation.Configuration

@Configuration
class HibernateMultiTenancyConfig(
    private val connectionProvider: TenantConnectionProvider,
    private val tenantIdentifierResolver: TenantIdentifierResolver
) : HibernatePropertiesCustomizer {

    override fun customize(hibernateProperties: MutableMap<String, Any>) {
        hibernateProperties[
            AvailableSettings.MULTI_TENANT_CONNECTION_PROVIDER
        ] = connectionProvider
        hibernateProperties[
            AvailableSettings.MULTI_TENANT_IDENTIFIER_RESOLVER
        ] = tenantIdentifierResolver
    }
}
