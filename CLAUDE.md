# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
./mvnw spring-boot:run        # Run the application
./mvnw test                   # Run all tests
./mvnw test -Dtest=ClassName  # Run a single test class
./mvnw clean package          # Build fat JAR
```

## Architecture

Spring Boot REST API for a sales system ("vendas-api"), built as a learning project from the "Spring Boot Expert" course. Java 21, Spring Boot 4.0.3.

**Package root**: `io.github.cssbreno.vendas_api`

**Layered structure** (in early development):
- `controller/` — REST controllers (currently `ProdutoController` with `/produtos` endpoints)
- `model/` — POJOs/entities using Lombok `@Data`

**Persistence**: H2 in-memory database (runtime) with Spring Data JPA. H2 console available at `/h2-console` when running.

**Testing**: Spring MVC test (`spring-boot-starter-webmvc-test`) and JPA test (`spring-boot-starter-data-jpa-test`) starters are available.
