# Tarefas

## Fundação

- [x] Configurar Spring Boot, Gradle e PostgreSQL local.
- [x] Criar `docker-compose.yml` e `devtools/start-local.sh`.
- [x] Adicionar Dockerfile multi-stage para o backend.
- [x] Adicionar serviço backend ao Docker Compose.
- [x] Expor `/actuator/health` para health checks do ALB.
- [x] Criar models de tenant, usuário, morador, convite e encomenda.
- [x] Criar ports de repositories.
- [x] Criar adapters JPA dos repositories.

## Tenants e autenticação

- [x] Criar `TenantController`.
- [x] Criar `TenantUseCase`.
- [ ] Criar DTOs de erro padronizados.
- [ ] Criar fluxo completo de usuário e associação account/tenant.
- [ ] Ajustar `/v1/auth/token` para retornar contexto multi-tenant.
- [x] Expor papel e permissões derivadas no perfil de usuário do tenant.
- [x] Representar `ADMIN` com `ALL` e autorizar listagem/criação global de
  tenants.
- [ ] Adicionar autorização explícita de conta ativa.
- [ ] Criar seed local de usuário administrador.

## Domínios funcionais

- [x] Criar use case e controller de moradores.
- [x] Criar use case de criação e listagem de encomendas.
- [x] Criar use cases de convite e revogação.
- [x] Restringir convites ao `tenantId` e `personId` autenticados.
- [x] Criar use case de validação idempotente de QR Code.
- [x] Criar autorização de chegada pelo morador.
- [x] Criar sincronização offline.

## Integração frontend

- [x] Manter mock server e mocks de domínio para desenvolvimento isolado.
- [x] Adicionar chave `NEXT_PUBLIC_USE_MOCKS` para alternar mock e backend.
- [ ] Trocar as relações do frontend para os endpoints reais.
- [ ] Criar cenários de quickstart com `NEXT_PUBLIC_USE_MOCKS=false`.

## Persistência e qualidade

- [x] Definir arquitetura CQRS incremental com PostgreSQL compartilhado.
- [x] Separar ports e handlers de commands e queries para convites.
- [x] Migrar as operações de escrita de convites para command handler.
- [x] Migrar as operações de leitura de convites para query handler.
- [x] Criar projeção de leitura para consulta pública de convites.
- [ ] Substituir `ddl-auto: update` por Flyway em ambientes não locais.
- [x] Criar migration de ownership por pessoa para convites.
- [ ] Criar testes unitários de regras de transição.
- [ ] Criar testes de integração com PostgreSQL.
- [ ] Adicionar auditoria e correlation ID.
- [ ] Remover permissões públicas de bootstrap em produção.
