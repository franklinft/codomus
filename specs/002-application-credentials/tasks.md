# Tarefas

## Domínio

- [ ] Criar `ApplicationCredentialModel`.
- [ ] Criar enum de status da aplicação.
- [ ] Criar modelo de escopos.
- [ ] Criar port `ApplicationCredentialRepository`.
- [ ] Criar port `ClientSecretProvider`.
- [ ] Criar port `TokenIssuer`.

## Persistência

- [ ] Criar entity JPA de aplicação.
- [ ] Criar associação de escopos.
- [ ] Criar referência do segredo sem armazenar seu valor.
- [ ] Criar migrations PostgreSQL.
- [ ] Criar repository adapter.

## STS

- [ ] Criar request com `grantType`, `clientId`, `clientSecret`, `scope`,
  `email` e `password`.
- [ ] Implementar fluxo `client_and_user`.
- [ ] Implementar fluxo `client_credentials`.
- [ ] Validar aplicação ativa e não revogada.
- [ ] Validar escopos.
- [ ] Emitir claims de aplicação.
- [ ] Emitir claims de usuário e tenant.
- [ ] Implementar refresh token conforme o grant.

## AWS

- [ ] Implementar adapter AWS Secrets Manager.
- [ ] Configurar IAM mínimo.
- [ ] Implementar cache e rotação.
- [ ] Redigir procedimento de revogação.
- [ ] Cobrir falha de Secrets Manager com erro não ambíguo.

## Segurança e verificação

- [ ] Adicionar redaction de `client_secret`.
- [ ] Adicionar rate limiting.
- [ ] Adicionar auditoria sem dados sensíveis.
- [ ] Criar testes de escopo não autorizado.
- [ ] Criar testes de segredo inválido e revogado.
- [ ] Criar testes de isolamento multi-tenant.
