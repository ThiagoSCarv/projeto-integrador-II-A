# Agenda Telefônica

Projeto desenvolvido para a **Pontifícia Universidade Católica de Goiás (PUC-GO)**, na disciplina
**Projeto Integrador II – A**. O desafio proposto consiste em implementar uma **Agenda Telefônica**:
uma aplicação para gerenciar contatos pessoais.

A solução é uma **API REST** em Java + Spring Boot, com persistência em PostgreSQL, que permite
**cadastrar**, **listar**, **buscar por nome**, **atualizar** e **remover** contatos. Cada contato
possui nome, telefone e e-mail.

## Stack

- Java 21 · Spring Boot 3.4.x (Web, Data JPA, Validation)
- PostgreSQL 16 (via Docker Compose)
- Lombok (geração de getters/setters e injeção de dependência)
- Maven (wrapper incluído: `./mvnw`)

## Pré-requisitos

- JDK 21+
- [Docker + Docker Compose](https://www.docker.com/products/docker-desktop/) — para subir o banco PostgreSQL

> O **Maven** não precisa ser instalado: o projeto já inclui o wrapper (`./mvnw`). Caso prefira
> instalar globalmente, baixe em [maven.apache.org/download](https://maven.apache.org/download.cgi).
>
> O **Insomnia** (opcional, para testar a API com a coleção [Insomnia.yaml](Insomnia.yaml)) pode ser
> baixado em [insomnia.rest/download](https://insomnia.rest/download).

## Como executar

```bash
# 1. Subir o banco PostgreSQL
docker compose up -d

# 2. Rodar a aplicação (API em http://localhost:8080)
./mvnw spring-boot:run
```

O schema da tabela `contato` é criado automaticamente (`spring.jpa.hibernate.ddl-auto: update`).

Na **primeira execução**, a aplicação popula a base com **20 contatos de exemplo** (via
`config/DataSeeder`). Para semear novamente, esvazie a tabela e reinicie a aplicação:

```bash
docker compose exec db psql -U agenda -d agenda -c "TRUNCATE contato RESTART IDENTITY;"
```

Para encerrar:

```bash
docker compose down       # adicione -v para apagar também os dados do banco
```

## Endpoints

| Operação        | Método | Caminho                   | Sucesso | Erros          |
|-----------------|--------|---------------------------|---------|----------------|
| Cadastrar       | POST   | `/contatos`               | 201     | 400 (validação)|
| Listar          | GET    | `/contatos`               | 200     | —              |
| Buscar por nome | GET    | `/contatos?nome={termo}`  | 200     | —              |
| Atualizar       | PUT    | `/contatos/{id}`          | 200     | 400, 404       |
| Remover por nome| DELETE | `/contatos?nome={nome}`   | 204     | 404            |

- A **busca** por nome é parcial e *case-insensitive* (ignora espaços nas extremidades do termo).
- A **remoção** por nome usa correspondência exata (*case-insensitive*) e remove todos os contatos
  com aquele nome; retorna 404 quando nenhum é encontrado.
- O campo `email` é **obrigatório** e validado como e-mail.

Há uma coleção pronta para o [Insomnia](https://insomnia.rest) em [Insomnia.yaml](Insomnia.yaml).

### Exemplos

```bash
# Cadastrar
curl -X POST http://localhost:8080/contatos \
  -H "Content-Type: application/json" \
  -d '{"nome":"Maria Silva","telefone":"+55 11 99999-0000","email":"maria@example.com"}'

# Listar
curl http://localhost:8080/contatos

# Buscar
curl "http://localhost:8080/contatos?nome=maria"

# Atualizar
curl -X PUT http://localhost:8080/contatos/1 \
  -H "Content-Type: application/json" \
  -d '{"nome":"Maria Silva","telefone":"+55 11 97777-2222","email":"maria.silva@example.com"}'

# Remover por nome
curl -X DELETE "http://localhost:8080/contatos?nome=Maria%20Silva"
```

## Estrutura

```text
src/main/java/com/agenda/
├── AgendaTelefonicaApplication.java   # bootstrap
├── config/DataSeeder.java             # popula 20 contatos na 1ª execução
├── model/Contato.java                 # entidade JPA
├── repository/ContatoRepository.java  # Spring Data JPA
├── service/ContatoService.java        # regras de negócio
├── controller/ContatoController.java  # endpoints REST
├── dto/                               # ContatoRequest / ContatoResponse
└── exception/                         # ContatoNaoEncontradoException + GlobalExceptionHandler
```
# projeto-integrador-II-A
