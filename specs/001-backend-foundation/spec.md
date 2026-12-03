# Fundação do backend Condomus

## Objetivo

Implementar a base de backend necessária para atender os fluxos observados no
frontend: autenticação, contexto multi-tenant, cadastro de tenants,
moradores, convites de visitantes, validação de QR Code e encomendas.

## Escopo

### Incluído

- Arquitetura hexagonal em Kotlin e Spring Boot.
- PostgreSQL local.
- Models de domínio independentes de JPA.
- Ports de entrada e saída.
- Adapters REST e PostgreSQL.
- Autenticação por token e refresh token.
- Isolamento por `tenantId`.
- Contratos HTTP versionados em `/v1`.

### Não incluído nesta primeira etapa

- Integração real com WhatsApp.
- Integração oficial com transportadoras.
- Armazenamento definitivo de imagens.
- Seleção de múltiplos tenants na interface.
- Fluxo completo de retirada de encomenda.

## Histórias de usuário

- Como administrador, quero cadastrar um tenant para iniciar um condomínio.
- Como usuário, quero autenticar e receber um contexto autorizado.
- Como morador, quero consultar moradores e autorizar chegadas.
- Como porteiro, quero criar e validar convites.
- Como porteiro, quero registrar encomendas associadas a um morador.
- Como porteiro, quero visualizar em um painel meu perfil, visitas agendadas e
  encomendas do condomínio.

## Regras de negócio

- Toda operação protegida deve validar o bearer token no backend.
- `personId`, `accountId` e `tenantId` devem pertencer à mesma associação.
- Somente contas ativas podem operar.
- Usuários vinculados a tenants inativas podem concluir a autenticação para
  receber uma mensagem de inelegibilidade, mas não podem operar recursos
  protegidos.
- A autenticação informa explicitamente `tenantActive`; o catálogo de tenants
  informa explicitamente `active`.
- Dados de um tenant não podem ser consultados por outro tenant.
- O papel de plataforma `ADMIN` recebe somente a permissão especial `ALL`,
  que autoriza listar e criar tenants globalmente, sem escopo de tenant.
- Papéis não administrativos mantêm permissões granulares e não podem listar
  ou criar tenants globalmente.
- Convite `preauthorized` pode ser validado uma vez.
- Convite `arrival` aguarda autorização do morador.
- Convite expirado, revogado, negado ou validado não pode ser reutilizado.
- Uma encomenda deve ser vinculada a um morador do tenant quando `residentId`
  for informado.
- O painel do porteiro deve retornar somente visitas ativas e encomendas do
  tenant do usuário autenticado.

## Critérios de aceite

- [ ] O projeto inicia com PostgreSQL local.
- [ ] `POST /v1/tenants` cria um tenant e seu schema.
- [x] `GET /v1/tenants` lista todos os tenants para `ADMIN` com `ALL` e
  rejeita os demais papéis.
- [x] `POST /v1/tenants` cria tenants para `ADMIN` com `ALL` e rejeita os
  demais papéis.
- [ ] Login retorna token e contexto de identidade.
- [x] O perfil de usuário retorna `role` e permissões derivadas; `ADMIN`
  retorna somente `ALL`, enquanto os demais papéis mantêm permissões granulares.
- [ ] Token inválido ou conta inativa não acessa recursos protegidos.
- [ ] Repositories filtram dados por tenant.
- [ ] Convites possuem transições de estado válidas.
- [ ] Moradores e encomendas podem ser persistidos.
- [ ] O build Gradle passa.

## Impacto técnico

- Stack: Kotlin, Spring Boot, Spring Security, Spring Data JPA e PostgreSQL.
- Arquitetura: domínio, ports, use cases e adapters.
- Persistência: entities JPA isoladas por adapters.
- Configuração local: `application-local.yml`.

## Fontes

- Especificação de referência do frontend:
  `../004-backend-reference/spec.md`.
- Código mockado do frontend:
  `app/mock/index.mjs`.
