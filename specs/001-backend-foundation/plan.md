# Plano técnico

## Arquitetura

```text
REST Controller
    -> Command or Query Handler
        -> Input Port
            -> Domain / Output Port
                -> PostgreSQL Adapter / external adapter
```

O domínio não deve depender de Spring, JPA, HTTP ou PostgreSQL.

## Organização

```text
src/main/kotlin/br/com/condomus/
├── core/domain/entities
├── core/domain/ports/input
├── core/domain/ports/output
├── core/adapters/inbound
├── core/adapters/outbound
└── usecases
```

## Estratégia

1. Definir models e enums no domínio.
2. Definir ports de entrada e saída.
3. Implementar entities e repositories JPA.
4. Implementar use cases sem expor entities.
5. Implementar controllers e DTOs.
6. Aplicar autenticação e filtro de tenant.
7. Criar migrations e seeds.
8. Validar com PostgreSQL local e testes de integração.

## CQRS incremental

O backend adotará CQRS no nível da aplicação, sem event sourcing, mensageria ou
bancos separados nesta fase. Comandos alteram estado; queries são somente
leitura e podem usar projeções ou DTOs específicos.

Repositories nunca são chamados diretamente por controllers ou pelo domínio.
Toda persistência passa por um input port implementado em `usecases`, que
depende apenas de output ports. Controllers são adapters HTTP e não orquestram
queries compostas.

Commands principais:

- criação de tenant, usuário, convite e encomenda;
- revogação e autorização de convite;
- validação de convite.

Queries principais:

- listagens de tenants, usuários, moradores, encomendas e convites;
- convites pendentes;
- consulta pública de convite.

O domínio de convites foi o primeiro migrado: `VisitorInvitationCommandHandler`
concentra mutações e `VisitorInvitationQueryHandler` concentra leituras. O
controller permanece responsável apenas pelo adapter HTTP e pelo mapeamento
dos dados de autenticação para os handlers.

O painel do porteiro reutiliza os endpoints de recursos existentes. A listagem
de convites retorna os convites do próprio usuário para moradores e todos os
convites do tenant para usuários `CONCIERGE` ou `ADMIN`; encomendas e perfil
seguem suas próprias rotas.

A consulta pública por token usa uma projeção de leitura com apenas `name`,
`visitorType`, `expiresAt` e `status`, evitando hidratar a entidade completa.

Cada handler deve receber o contexto autenticado quando necessário e aplicar
o escopo por `tenantId` e `personId` no port/query, sem confiar em IDs enviados
pelo cliente.

Para consultas de porteiro, o escopo é `tenantId` e o papel deve ser
`CONCIERGE` ou `ADMIN`. A autorização ocorre no query use case, antes da
consulta aos output ports, mesmo que a interface esconda recursos de outros
perfis.

O papel de plataforma `ADMIN` é representado pela permissão especial `ALL`,
derivada no backend. Os endpoints de listagem e criação de tenants validam
essa permissão global antes de consultar ou alterar o catálogo; papéis
não administrativos continuam usando permissões granulares e escopo de
tenant.

Na primeira fase, o PostgreSQL continuará sendo usado para leitura e escrita.
Não serão introduzidos event sourcing, Kafka, filas, bancos separados ou
consistência eventual. A separação ocorrerá gradualmente, preservando os
controllers como adapters HTTP e o domínio sem dependências de Spring, JPA
ou HTTP.

## Contratos e adapters HTTP

- Controllers dependem somente de ports de entrada (`*UseCase`).
- Repositories são acessados exclusivamente por implementações `*UseCaseImpl`.
- `Command` representa entrada do caso de uso.
- `Reply` representa resposta HTTP e fica em `adapters/inbound/dtos`.
- Resultados internos do caso de uso usam nomes de aplicação/domínio, como
  `VisitorValidationOutcome`, e nunca dependem de HTTP.
- O frontend mantém mocks disponíveis por padrão em desenvolvimento. A
  integração real é ativada com `NEXT_PUBLIC_USE_MOCKS=false`; isso permite
  desenvolver a interface sem depender do backend.

## Decisões

- Identificadores serão UUID no domínio, salvo compatibilidade legada.
- Tokens de convite serão armazenados como hash.
- O token JWT carregará apenas claims necessários e verificáveis.
- O backend é a única fonte de verdade para autenticação e autorização.
- `ddl-auto: update` é aceitável somente no desenvolvimento; produção deve
  utilizar migrations versionadas.
- CQRS será incremental e aplicado no nível da aplicação.
