# Credit Engine

API REST desenvolvida com **Spring Boot** para gerenciamento de operações de crédito.

O projeto foi construído utilizando boas práticas de arquitetura em camadas, versionamento de banco com Flyway e persistência em PostgreSQL utilizando Docker.

---

## Tecnologias

- Java 21
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- PostgreSQL
- Flyway
- Docker
- Maven
- Lombok
- Swagger/OpenAPI

---

## Arquitetura

```
Controller
      ↓
Service
      ↓
Business Validator
      ↓
Repository
      ↓
PostgreSQL
```

Estrutura do projeto:

```
src/main/java/br/com/srm/credit_engine

├── controller
├── dto
├── entity
├── exception
├── mapper
├── repository
├── service
│   ├── impl
│   └── validation
├── util
└── config
```

---

## Funcionalidades implementadas

### Cadastro de crédito

```
POST /credits
```

Responsável por cadastrar um novo crédito.

Exemplo:

```json
{
  "customerName": "João Silva",
  "customerDocument": "12345678901",
  "creditValue": 10000,
  "numberOfInstallments": 10,
  "interestRate": 2.5
}
```

---

### Consulta por ID

```
GET /credits/{id}
```

Retorna um crédito existente.

---

## Banco de dados

O banco é executado via Docker.

```
docker compose up -d
```

A aplicação utiliza:

- PostgreSQL 16
- Flyway
- Hibernate
- Spring Data JPA

Migration atual:

```
V1__create_credit_table.sql
```

---

## Modelo da tabela

```
credit
```

Campos:

- id
- customer_name
- customer_document
- credit_value
- number_of_installments
- installment_value
- interest_rate
- created_at

---

## Validações

### Bean Validation

- Nome obrigatório
- Documento obrigatório
- Valor maior que zero
- Juros maior que zero
- Parcelas maiores que zero

### Regras de negócio

Implementadas em:

```
CreditBusinessValidator
```

Regras atuais:

- crédito máximo de R$ 1.000.000,00
- parcelas entre 1 e 48
- juros positivos
- CPF/CNPJ contendo 11 ou 14 dígitos

---

## Tratamento de exceções

Foi implementado um tratamento global utilizando:

```
@RestControllerAdvice
```

Exceções tratadas:

- BusinessException
- ResourceNotFoundException
- ValidationException
- Exception

---

## Documentação

Swagger:

```
http://localhost:8080/swagger-ui.html
```

---

## Como executar

### Subir banco

```
docker compose up -d
```

### Executar aplicação

```
./mvnw spring-boot:run
```

Windows

```
mvnw.cmd spring-boot:run
```

---

## Próximas implementações

- Atualização de crédito
- Exclusão de crédito
- Testes unitários
- Testes de integração
- Cobertura de testes
- CI/CD