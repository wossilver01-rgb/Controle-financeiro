# 💰 FinanceControl — API de Controle Financeiro Pessoal

API REST em desenvolvimento para gerenciamento de finanças pessoais, com controle de usuários, categorias e transações (receitas e despesas), construída com foco em boas práticas de arquitetura, versionamento de banco de dados e testes automatizados.

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java 27
* **Framework:** Spring Boot 4.2.0
* **Persistência:** Spring Data JPA / Hibernate
* **Banco de Dados:** PostgreSQL 17.12 (produção/dev) e H2 (testes)
* **Migrations:** Flyway
* **Validação e Monitoramento:** Bean Validation e Spring Boot Actuator
* **Build e Ambiente:** Maven, Docker Compose

---

## ⚙️ Estrutura e Configuração

* **Perfis de ambiente separados:** `dev`, `prod` e `test` (`application-*.properties`)
* **Segurança de credenciais:** variáveis de ambiente documentadas em `.env.example` e protegidas via `.gitignore`
* **Containerização:** `docker-compose.yml` configurado para subir o ambiente de banco de dados

---

## 🗄️ Banco de Dados e Migrations (Flyway)

O schema do banco `finance_control` é versionado via Flyway (`src/main/resources/db/migration/`):

| Versão | Arquivo | Tabela | Status |
| :--- | :--- | :--- | :--- |
| `V1` | `V1__create_users_table.sql` | `users` | ✅ Aplicada |
| `V2` | `V2__CreateCategoriesTable.sql` | `categories` | ✅ Aplicada |
| `V3` | `V3__create_transactions_table.sql` | `transactions` | 🚧 Em andamento |

---

## 📊 Progresso do Desenvolvimento

| Camada | Concluído | Próximos Passos |
| :--- | :--- | :--- |
| **Configuração & Infra** | Spring Boot, PostgreSQL, Flyway, Docker Compose, Perfis | — |
| **Entities / Enums** | `User`, `UserRole` | `Category`, `Transaction`, `TransactionType`, `TransactionStatus` |
| **Repositories** | `UserRepository` | `CategoryRepository`, `TransactionRepository` |
| **DTOs / Services** | — | DTOs (`record`), regras de negócio e validações |
| **Exceptions** | — | Tratamento global (`@RestControllerAdvice` com `ProblemDetail`) |
| **Controllers** | `HealthController` (`GET /api/v1/health`) | Endpoints REST para `users`, `categories` e `transactions` |
| **Testes** | `BackendApplicationTests`, `HealthControllerTest`, `UserRepositoryTest` | Testes de integração e unidade para novas camadas |

---
