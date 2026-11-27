# Plano técnico

## Arquitetura

```text
REST Controller
    -> Input Port
        -> Use Case
            -> Output Port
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

## Decisões

- Identificadores serão UUID no domínio, salvo compatibilidade legada.
- Tokens de convite serão armazenados como hash.
- O token JWT carregará apenas claims necessários e verificáveis.
- O backend é a única fonte de verdade para autenticação e autorização.
- `ddl-auto: update` é aceitável somente no desenvolvimento; produção deve
  utilizar migrations versionadas.
