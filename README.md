# Trefle Plant Diagnosis Platform – PC2

This project is part of the PC2 exam for the course.  
It implements a REST API for managing plant information using Domain-Driven Design and Spring Boot.

## Technology Stack

- Java 25
- Spring Boot 3.5.8
- Spring Web
- Spring Data JPA
- MySQL (schema: `plantdb`)
- Springdoc OpenAPI + Swagger UI

## Main Features

- Create plants with name, scientific name, status, family and author.
- Query plants by family.
- Domain-Driven Design with bounded contexts: `shared` and `plant`.
- CQRS pattern with separate command and query services.
- Custom physical naming strategy for database objects (snake case and plural table names).

## Author

- **Full name:** Tu Nombre Completo
- **Student code:** u202214406
