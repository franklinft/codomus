# Contrato: autenticação

## Gerar token

`POST /v1/auth/token`

```json
{
  "email": "usuario@exemplo.com",
  "password": "senha"
}
```

Response esperada:

```json
{
  "accessToken": "jwt",
  "expiresIn": 120,
  "refreshToken": "jwt"
}
```

O contrato final deve incluir o contexto autorizado:

```json
{
  "personId": "uuid",
  "accountId": "id",
  "tenantId": "uuid",
  "accountStatus": "ACTIVE",
  "tenantActive": true
}
```

`tenantActive` é obrigatório e representa o estado da tenant associada ao
usuário. Usuários de tenants inativas podem concluir a autenticação para que o
frontend exiba a tela de inelegibilidade, mas não podem acessar recursos
protegidos.

O perfil autenticado está disponível em:

`GET /v1/tenants/{tenantId}/users/{personId}`

Além dos campos de identidade e status existentes, a resposta inclui o papel
efetivo e as permissões derivadas pelo backend:

```json
{
  "personId": "uuid",
  "accountId": 1,
  "tenantId": "uuid",
  "email": "admin@exemplo.com",
  "name": "Administrador",
  "role": "ADMIN",
  "permissions": ["ALL"],
  "accountStatus": "ACTIVE",
  "active": true
}
```

O endpoint mantém a consulta do próprio perfil para qualquer usuário ativo.
Usuários com papel `ADMIN` recebem a permissão global `ALL`; os demais papéis
recebem somente permissões granulares e permanecem limitados ao próprio tenant.
As permissões não são aceitas do cliente nem armazenadas como segredo; são
derivadas do papel persistido no backend.

## Renovar token

`POST /v1/auth/refresh`

```json
{
  "refreshToken": "jwt"
}
```

Credenciais inválidas, token inválido e conta inativa devem retornar erro
sem revelar qual informação falhou.
