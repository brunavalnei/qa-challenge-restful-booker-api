# QA Challenge - Restful Booker API

Projeto de automação de testes de API desenvolvido para validação da API pública Restful Booker.

O objetivo deste projeto é validar os principais fluxos CRUD da API, além de cenários de validação de payload, tratamento de erros e análise crítica do comportamento da aplicação.

---

# Tecnologias utilizadas

- Java 17
- Maven
- Rest Assured
- JUnit 5
- Hamcrest
- Allure Reports

---

# Estrutura do projeto

```text
qa-challenge-restful-booker-api/
├── .allure/
├── allure-results/
├── src/
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   ├── payloads/
│       │   ├── specs/
│       │   ├── tests/
│       │   └── utils/
│       └── resources/
├── target/
├── .editorconfig
├── .gitignore
├── pom.xml
└── README.md
```

---

# Classes de teste implementadas

- AuthTest
- PingTest
- BookingCrudTest
- CreateBookingValidationTest
- GetBookingValidationTest
- PutBookingValidationTest
- RequiredFieldsTest

---

# Cenários automatizados

## Autenticação

Cenários implementados:

- Geração de token com credenciais válidas
- Validação de autenticação para endpoints protegidos

---

## CRUD de reservas

Fluxo automatizado:

```text
POST → GET → PUT → GET → DELETE → GET
```

Validações realizadas:

- Criação de reserva
- Consulta da reserva criada
- Atualização dos dados da reserva
- Validação dos dados atualizados
- Exclusão da reserva
- Validação de inexistência após exclusão

---

## Filtros e buscas

Cenários implementados:

- Busca por firstname
- Busca por lastname
- Busca por checkin e checkout
- Consulta de booking inexistente

---

## Validações de payload e tratamento de erros

Cenários implementados:

- Booking sem body
- Booking sem depositpaid
- Booking sem totalprice
- Booking com depositpaid vazio
- Booking com totalprice vazio
- Booking com depositpaid inválido
- Booking com totalprice inválido
- Consulta de booking inexistente
- Exclusão sem autenticação
- Atualização com payload inválido

---

# Bugs e melhorias identificados

Durante os testes foram identificados comportamentos inconsistentes na API.

## Falta de validação de regras de negócio

A API permite:

- Criação sem firstname
- Criação sem lastname
- Criação sem bookingdates
- Criação com checkin maior que checkout
- Criação com datas inválidas
- Criação de reservas duplicadas
- Criação com totalprice textual
- Criação com firstname vazio
- Criação com lastname vazio

Resultado atual:

```text
HTTP 200 OK
```

Resultado esperado:

```text
HTTP 400 Bad Request
```

---

# Como executar o projeto

## Clonar repositório

```bash
git clone <url-do-repositorio>
```

---

## Instalar dependências

```bash
mvn clean install
```

---

## Executar todos os testes

```bash
mvn clean test
```

---

## Executar teste específico

CRUD:

```bash
mvn -Dtest=BookingCrudTest test
```

Validações:

```bash
mvn -Dtest=CreateBookingValidationTest test
```

---

## Gerar relatório Allure

```bash
mvn allure:serve
```

O relatório apresenta:

- status dos testes
- etapas executadas
- tempo de execução
- testes ignorados
- detalhes dos cenários

---

O projeto utiliza Allure Report para geração de evidências automatizadas dos testes executados.

Também foram adicionadas capturas de tela contendo:

- overview da execução
- suítes executadas
- cenários positivos
- cenários negativos
- bugs identificados

---

# Observações

Os cenários marcados como skipped representam bugs conhecidos identificados durante a análise da API.

O projeto foi estruturado buscando:

- Organização
- Reutilização de código
- Clareza dos testes
- Cobertura dos principais fluxos
- Análise crítica da API
- Facilidade de manutenção