# Plano técnico

## Ports da arquitetura hexagonal

O domínio deve depender de abstrações:

```text
ApplicationCredentialRepository
ClientSecretProvider
TokenIssuer
AuditPort
```

Adapters previstos:

```text
PostgresApplicationCredentialRepository
AwsSecretsManagerClientSecretProvider
JwtTokenIssuer
SecurityAuditAdapter
```

O adapter AWS não deve vazar tipos do SDK para o domínio ou para os
controllers.

## Fluxo interno

1. Controller recebe o request de token.
2. Use case valida o `grantType`.
3. Repository busca a aplicação pelo `clientId`.
4. Use case verifica se a aplicação está ativa.
5. `ClientSecretProvider` resolve o segredo por referência.
6. Use case compara o segredo recebido de forma segura.
7. Escopos solicitados são validados.
8. No fluxo de usuário, a identidade e a associação ativa são carregadas.
9. `TokenIssuer` cria o access token.
10. Auditoria registra sucesso ou falha sem dados sensíveis.

## AWS Secrets Manager

O banco armazena somente `secretReference`, por exemplo:

```text
condomus/prod/apps/{appId}/client-secret
```

O valor do segredo fica no AWS Secrets Manager. O acesso deve usar IAM com
permissão mínima, cache com TTL curto e tratamento explícito de indisponibilidade.

## Compatibilidade

O endpoint atual `/v1/auth/token` deve evoluir sem mover a responsabilidade de
autenticação para o frontend. O frontend somente envia o request e utiliza o
token retornado.
