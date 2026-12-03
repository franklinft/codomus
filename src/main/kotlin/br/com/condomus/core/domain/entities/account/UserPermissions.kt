package br.com.condomus.core.domain.entities.account

object UserPermissions {
    const val ALL = "ALL"
    const val TENANTS_READ = "tenants.read"
    const val TENANTS_CREATE = "tenants.create"
    const val VISITOR_READ = "visitor:read"
    const val VISITOR_WRITE = "visitor:write"
    const val VISITOR_VALIDATE = "visitor:validate"
    const val PACKAGE_READ = "package:read"
    const val PACKAGE_WRITE = "package:write"

    fun forRole(role: String): Set<String> =
        when (role.uppercase()) {
            "ADMIN" -> linkedSetOf(ALL)
            "CONCIERGE" -> linkedSetOf(
                VISITOR_READ,
                VISITOR_WRITE,
                VISITOR_VALIDATE,
                PACKAGE_READ,
                PACKAGE_WRITE
            )
            else -> linkedSetOf(
                VISITOR_READ,
                PACKAGE_READ
            )
        }
}
