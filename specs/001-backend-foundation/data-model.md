# Modelo de dados

## Tenant

| Campo | Tipo | Regra |
|---|---|---|
| `id` | UUID | Identificador |
| `name` | varchar | Obrigatório |
| `schemaName` | varchar | Único e seguro |
| `active` | boolean | Default `true` |
| `createdAt` | timestamp | Gerado pelo servidor |

## User / Person

| Campo | Tipo | Regra |
|---|---|---|
| `id` | UUID | `personId` |
| `email` | varchar | Único |
| `passwordHash` | varchar | Nunca exposto |
| `accountId` | bigint | Associação autorizada |
| `tenantId` | UUID | Associação autorizada |
| `accountStatus` | enum | `ACTIVE`, `INACTIVE`, `SUSPENDED`, `CANCELLED` |
| `active` | boolean | Usuário habilitado |

## Resident

`id`, `tenantId`, `name`, `apartment`, `address` e `block`.

## VisitorInvitation

`id`, `tenantId`, `residentId`, `visitorName`, `visitorType`,
`authorizationMode`, `apartment`, `block`, `createdAt`, `expiresAt`,
`status`, `qrCodeTokenHash`, `publicUrl` e timestamps de autorização/validação.

Estados:

```text
PENDING
AWAITING_CONFIRMATION
VALIDATED
DENIED
REVOKED
EXPIRED
```

## Package

`id`, `tenantId`, `residentId`, `recipientName`, `apartment`, `address`,
`carrier`, `trackingCode`, `status`, `receivedAt` e `photoUrl`.

## Integridade

- Todas as entidades funcionais devem possuir `tenantId`.
- `residentId` deve pertencer ao mesmo tenant do registro.
- Convite e encomenda não podem apontar para morador de outro tenant.
- Tokens de convite não devem ser persistidos em texto puro.
