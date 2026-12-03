package br.com.condomus.core.config

object TenantContext {
    const val PUBLIC_SCHEMA = "public"

    private val currentSchema = ThreadLocal.withInitial { PUBLIC_SCHEMA }

    fun get(): String = currentSchema.get()

    fun set(schemaName: String) {
        require(schemaName == PUBLIC_SCHEMA || schemaName.matches(SCHEMA_PATTERN)) {
            "Nome de schema de tenant inválido"
        }
        currentSchema.set(schemaName)
    }

    fun clear() {
        currentSchema.remove()
    }

    private val SCHEMA_PATTERN = Regex("tenant_[a-f0-9]{8,32}")
}
