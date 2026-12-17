# DroneLog

API REST para registrar drones, pilotos e missões de voo, com regras de negócio, validações e documentação Swagger. O código da aplicação fica em [`rec-dronelog-adap-main/`](rec-dronelog-adap-main/).

## Stack

Java · Spring Boot 3.5 · Spring Data JPA · PostgreSQL · Bean Validation · Springdoc OpenAPI · Maven

## Como rodar

1. Crie o banco `DroneLog` em um PostgreSQL local na porta `5432`.
2. Ajuste usuário e senha em `rec-dronelog-adap-main/src/main/resources/application.properties`.
3. Execute:

```bash
cd rec-dronelog-adap-main
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080` e o Swagger em `http://localhost:8080/swagger-ui.html`.

## Status

Projeto de curso, arquivado para consulta.
