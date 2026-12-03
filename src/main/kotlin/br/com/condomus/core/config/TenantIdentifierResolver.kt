package br.com.condomus.core.config

import org.hibernate.context.spi.CurrentTenantIdentifierResolver
import org.springframework.stereotype.Component

@Component
class TenantIdentifierResolver : CurrentTenantIdentifierResolver<String> {
    override fun resolveCurrentTenantIdentifier(): String =
        TenantContext.get()

    override fun validateExistingCurrentSessions(): Boolean = true
}
