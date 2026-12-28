# API REST de Biblioteca

API para cadastro e controle de empréstimos de livros, desenvolvida com **Quarkus, JPA/Hibernate ORM, PostgreSQL e Docker**.

## Como executar

Pré-requisitos: Docker, Docker Compose, Java e Maven.

1. Inicie o PostgreSQL:
   ```bash
   docker compose up -d
   ```
2. Confira a conexão em `src/main/resources/application.properties`:
   ```properties
   quarkus.datasource.db-kind=postgresql
   quarkus.datasource.username=quarkus
   quarkus.datasource.password=quarkus
   quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5433/quarkusdb
   quarkus.hibernate-orm.schema-management.strategy=update
   ```
3. Inicie a aplicação:
   ```bash
   mvn quarkus:dev
   ```

API: `http://localhost:8080` | Swagger UI: `http://localhost:8080/q/swagger-ui`

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | `/livros` | Cadastrar livro |
| GET | `/livros` | Listar livros |
| GET | `/livros/{id}` | Buscar por ID |
| GET | `/livros?autor=nome` | Filtrar por autor |
| PUT | `/livros/{id}` | Atualizar livro |
| DELETE | `/livros/{id}` | Excluir livro disponível |
| PATCH | `/livros/{id}/emprestar` | Emprestar livro disponível |
| PATCH | `/livros/{id}/devolver` | Devolver livro emprestado |

## Exemplos com curl

**Cadastrar livro:**

```bash
curl -i -X POST http://localhost:8080/livros \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Dom Casmurro","autor":"Machado de Assis","isbn":"9788535914849","anoPublicacao":1899}'
```

Anote o `id` retornado no cadastro. Nos exemplos seguintes, substitua `1` pelo ID criado.

**Emprestar livro:**

```bash
curl -i -X PATCH http://localhost:8080/livros/1/emprestar
```

**Devolver livro:**

```bash
curl -i -X PATCH http://localhost:8080/livros/1/devolver
```

> O banco usa a porta `5433` no host e `5432` dentro do contêiner. A atualização automática do esquema é indicada somente para desenvolvimento.
