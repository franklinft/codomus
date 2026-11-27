# Contrato: STS e credenciais de aplicação

## Emissão de token

`POST /v1/auth/token`

### Fluxo `client_and_user`

```json
{
  "grantType": "client_and_user",
  "clientId": "client-id",
  "clientSecret": "client-secret",
  "email": "usuario@exemplo.com",
  "password": "senha",
  "scope": "visitor:read package:write"
}
```

### Fluxo `client_credentials`

```json
{
  "grantType": "client_credentials",
  "clientId": "client-id",
  "clientSecret": "client-secret",
  "scope": "package:read"
}
```

Response:

```json
{
  "accessToken": "jwt",
  "tokenType": "Bearer",
  "expiresIn": 900,
  "refreshToken": null,
  "scope": "package:read",
  "tokenTypeClaim": "application"
}
```

No fluxo de usuário, a resposta também deve incluir o contexto autorizado:

```json
{
  "personId": "uuid",
  "accountId": "account-id",
  "tenantId": "uuid"
}
```

## Cadastro de aplicação

O futuro portal deve disponibilizar operações administrativas para criar,
editar, suspender, revogar e rotacionar uma aplicação. O valor do segredo não
deve ser retornado após a criação; deve ser exibido uma única vez ou entregue
por mecanismo seguro.
