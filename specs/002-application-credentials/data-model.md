# Modelo de dados

## ApplicationCredential

| Campo | Tipo | Regra |
|---|---|---|
| `appId` | UUID | Identificador interno da aplicação |
| `clientId` | varchar | Público e único |
| `name` | varchar | Obrigatório |
| `appAcronym` | varchar | Obrigatório |
| `acronym` | varchar | Obrigatório |
| `description` | varchar | Opcional |
| `secretReference` | varchar | Referência AWS, nunca o segredo |
| `status` | enum | `ACTIVE`, `REVOKED`, `SUSPENDED` |
| `createdAt` | timestamp | Gerado pelo servidor |
| `updatedAt` | timestamp | Atualizado pelo servidor |

## ApplicationScope

| Campo | Tipo | Regra |
|---|---|---|
| `id` | UUID | Identificador |
| `appId` | UUID | Aplicação |
| `scope` | varchar | Único por aplicação |
| `active` | boolean | Permite revogação individual |

## Claims de token

### Token de usuário

```json
{
  "sub": "personId",
  "token_type": "user",
  "client_id": "public-client-id",
  "account_id": "account-id",
  "tenant_id": "tenant-id",
  "scope": "visitor:read package:write",
  "jti": "uuid"
}
```

### Token de aplicação

```json
{
  "sub": "appId",
  "token_type": "application",
  "client_id": "public-client-id",
  "scope": "package:read",
  "jti": "uuid"
}
```

Token de aplicação não deve conter `personId` falso nem conceder acesso
implicitamente a recursos de usuário.
