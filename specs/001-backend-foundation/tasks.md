# Tarefas

## Fundação

- [x] Configurar Spring Boot, Gradle e PostgreSQL local.
- [x] Criar `docker-compose.yml` e `devtools/start-local.sh`.
- [x] Criar models de tenant, usuário, morador, convite e encomenda.
- [x] Criar ports de repositories.
- [x] Criar adapters JPA dos repositories.

## Tenants e autenticação

- [x] Criar `TenantController`.
- [x] Criar `TenantUseCase`.
- [ ] Criar DTOs de erro padronizados.
- [ ] Criar fluxo completo de usuário e associação account/tenant.
- [ ] Ajustar `/v1/auth/token` para retornar contexto multi-tenant.
- [ ] Adicionar autorização explícita de conta ativa.
- [ ] Criar seed local de usuário administrador.

## Domínios funcionais

- [ ] Criar use case e controller de moradores.
- [ ] Criar use case de criação e listagem de encomendas.
- [ ] Criar use cases de convite e revogação.
- [ ] Criar use case de validação idempotente de QR Code.
- [ ] Criar autorização de chegada pelo morador.
- [ ] Criar sincronização offline.

## Persistência e qualidade

- [ ] Substituir `ddl-auto: update` por Flyway em ambientes não locais.
- [ ] Criar migrations versionadas.
- [ ] Criar testes unitários de regras de transição.
- [ ] Criar testes de integração com PostgreSQL.
- [ ] Adicionar auditoria e correlation ID.
- [ ] Remover permissões públicas de bootstrap em produção.
