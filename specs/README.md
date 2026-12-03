# Especificações

Esta pasta contém as especificações funcionais e técnicas do backend
Condomus.

As regras operacionais de arquitetura, CQRS e dependências entre camadas estão
em [`../PLAYBOOK.md`](../PLAYBOOK.md). O playbook deve ser consultado antes de
criar controllers, use cases, queries ou adapters.

Cada funcionalidade deve possuir uma pasta numerada com:

```text
specs/
└── 001-backend-foundation/
    ├── spec.md
    ├── plan.md
    ├── tasks.md
    ├── quickstart.md
    ├── data-model.md
    └── contracts/
```

- `spec.md`: requisitos e comportamento esperado.
- `plan.md`: decisões arquiteturais e estratégia de implementação.
- `tasks.md`: tarefas executáveis e dependências.
- `quickstart.md`: cenários verificáveis localmente.
- `data-model.md`: entidades, relacionamentos e integridade.
- `contracts/`: contratos HTTP e integrações.
