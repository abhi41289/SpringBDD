# SpringBDD

BDD-style API test suite for a Spring Boot microservice, written in Java with Cucumber, RestAssured and JUnit.

The repository contains a small Employee REST service (`oemicroservices`) and the tests that verify it, so the whole thing runs with one command and no external environment.

## What it shows

- **Cucumber + Spring integration:** a shared `@CucumberContextConfiguration` boots the service once on a random port and injects it into the step definitions.
- **Readable scenarios:** Gherkin feature files for listing, viewing and adding employees, mapped to reusable, parameterised steps.
- **API assertions with RestAssured:** status codes and JSON body checks through `jsonPath`.
- **Integration tests with `TestRestTemplate`:** Arrange / Act / Assert tests for GET by id, GET all and POST.
- **CI:** GitHub Actions runs the full suite on every push and pull request and keeps the Cucumber HTML report as an artifact.

## Endpoints under test

| Method | Path | Purpose |
|---|---|---|
| GET | `/employees` | List all employees |
| GET | `/employees/{id}` | Get one employee |
| POST | `/AddEmployee` | Add an employee |
| PUT | `/UpdateEmployee/{id}` | Update an employee |
| DELETE | `/DeleteEmployee/{id}` | Delete an employee |

## Project layout

```
oemicroservices/
├── src/main/java/org/oe/oemicroservices/   # Spring Boot service (controller, service, model)
└── src/test/java/
    ├── features/                           # Gherkin feature files
    ├── Steps/                              # Cucumber step definitions (RestAssured)
    ├── springbootcucumber/                 # Cucumber runner + Spring context config
    └── org/oe/oemicroservices/             # TestRestTemplate integration tests
```

## Run it

Requires Java 17 or later.

```bash
cd oemicroservices
./mvnw test
```

The Cucumber HTML report is written to `oemicroservices/target/cucumber-report.html`.

## Stack

Java 17 · Spring Boot 3 · Cucumber 7 · RestAssured 5 · JUnit · Maven · GitHub Actions

## Next

- Scenarios for update and delete, including negative cases (unknown id returns 404)
- Schema validation of response bodies
