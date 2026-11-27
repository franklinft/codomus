# Credenciais de aplicações e emissão de tokens

## Objetivo

Evoluir o serviço de autenticação para suportar um Security Token Service
(STS) próprio, com aplicações cadastradas em um futuro portal de credenciais.
O `client_id` identifica a aplicação e o `client_secret` é resolvido
exclusivamente pelo AWS Secrets Manager.

## Escopo

### Incluído

- Cadastro e gestão de aplicações clientes.
- Geração de `client_id` pelo portal de credenciais.
- Associação de escopos ao `client_id`.
- Resolução e rotação de `client_secret` via AWS Secrets Manager.
- Fluxo de token para aplicação e usuário.
- Fluxo de token somente para aplicação.
- Claims de escopo, aplicação e contexto multi-tenant.
- Auditoria, expiração e revogação de credenciais.

### Não incluído nesta etapa

- Implementação imediata do portal visual.
- Persistência do `client_secret` no PostgreSQL.
- Uso do AWS STS como emissor do token de negócio.
- Permissões finais de cada escopo.

## Fluxos de emissão

### Token de usuário

Requer:

- `client_id`;
- `client_secret`;
- `email`;
- `password`.

O STS valida a aplicação, resolve o segredo no Secrets Manager, valida o
usuário e sua associação ativa com conta e tenant, e emite um token com
identidade de pessoa.

### Token de aplicação

Requer:

- `client_id`;
- `client_secret`;
- `scope` solicitado, limitado aos escopos cadastrados para a aplicação.

Esse token representa a aplicação e não uma pessoa. Ele não pode executar
operações que exigem autorização de morador sem uma identidade de usuário.

## Dados da aplicação

O portal deve cadastrar:

- `appId`;
- `name`;
- `appAcronym`;
- `acronym`;
- `description`;
- `scopes`.

`appAcronym` e `acronym` são campos distintos conforme decisão do produto.

## Regras de segurança

- O `client_secret` nunca é persistido em texto puro no banco.
- O backend resolve o segredo no AWS Secrets Manager usando uma referência
  associada ao aplicativo.
- O segredo nunca aparece em logs, traces, mensagens de erro ou respostas.
- O `client_id` não é segredo e pode aparecer em logs de auditoria.
- Toda emissão exige TLS em ambientes não locais.
- A aplicação deve estar ativa e não revogada.
- Escopo solicitado deve ser subconjunto dos escopos permitidos.
- Tokens devem possuir expiração curta e `jti` único.
- Rotação de segredo deve permitir janela controlada de transição.
- Rate limiting deve ser aplicado por `client_id` e origem.

## Critérios de aceite

- [ ] Aplicação possui `appId`, `clientId` e metadados completos.
- [ ] O portal associa escopos permitidos ao `clientId`.
- [ ] `client_secret` é obtido somente via AWS Secrets Manager.
- [ ] Fluxo usuário exige credenciais da aplicação e do usuário.
- [ ] Fluxo aplicação exige somente credenciais da aplicação.
- [ ] Escopos não autorizados são rejeitados.
- [ ] Token identifica aplicação, tipo de concessão e escopos.
- [ ] Token de usuário contém `personId`, `accountId` e `tenantId`.
- [ ] Token de aplicação não simula uma pessoa.
- [ ] Segredos não aparecem em logs ou respostas.
- [ ] Rotação e revogação invalidam novas emissões.
